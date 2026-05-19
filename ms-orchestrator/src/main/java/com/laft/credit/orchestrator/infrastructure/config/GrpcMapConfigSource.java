package com.laft.credit.orchestrator.infrastructure.config;

import org.eclipse.microprofile.config.spi.ConfigSource;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GrpcMapConfigSource implements ConfigSource {

    private static final String MAP_PROPERTY = "grpc.client-server.map";
    private Map<String, String> properties = new HashMap<>();

    @Override
    public Map<String, String> getProperties() {
        // This is tricky because we need to parse the map property which might not be loaded yet
        // But Quarkus calls this multiple times.
        return properties;
    }

    @Override
    public java.util.Set<String> getPropertyNames() {
        parseMapIfNecessary();
        java.util.Set<String> names = new java.util.HashSet<>();
        for (String client : properties.keySet()) {
            names.add("quarkus.grpc.clients." + client + ".host");
            names.add("quarkus.grpc.clients." + client + ".port");
        }
        return names;
    }

    @Override
    public String getValue(String propertyName) {
        if (propertyName.startsWith("quarkus.grpc.clients.")) {
            parseMapIfNecessary();
            
            String[] parts = propertyName.split("\\.");
            if (parts.length >= 5) {
                String clientName = parts[3];
                String setting = parts[4];
                
                String endpoint = findEndpoint(clientName);
                if (endpoint != null) {
                    String value = null;
                    if ("host".equals(setting)) value = extractHost(endpoint);
                    if ("port".equals(setting)) value = extractPort(endpoint);
                    
                    if (value != null) {
                        System.out.println("GRPC_MAP_CONFIG: Resolved " + propertyName + " -> " + value);
                        return value;
                    }
                }
            }
        }
        return null;
    }

    private void parseMapIfNecessary() {
        if (!properties.isEmpty()) return;
        
        String mapValue = System.getProperty(MAP_PROPERTY);
        if (mapValue == null) mapValue = System.getenv("GRPC_CLIENT_SERVER_MAP");
        if (mapValue == null) mapValue = System.getenv("grpc_client_server_map");
        
        if (mapValue == null) {
            // Fallback for local dev if not set
            mapValue = "{ 'dni':'localhost:9090/ms-dni-validator', 'risks':'localhost:9090/ms-risks' }";
            System.out.println("GRPC_MAP_CONFIG: Using fallback map: " + mapValue);
        }

        System.out.println("GRPC_MAP_CONFIG: Parsing map: " + mapValue);
        Pattern pattern = Pattern.compile("'([^']+)':'([^']+)'");
        Matcher matcher = pattern.matcher(mapValue);
        while (matcher.find()) {
            String key = matcher.group(1);
            String val = matcher.group(2);
            properties.put(key, val);
            System.out.println("GRPC_MAP_CONFIG: Mapped " + key + " -> " + val);
        }
    }

    private String findEndpoint(String clientName) {
        // Match dni -> ms-dni-validator or similar
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            if (entry.getKey().contains(clientName) || clientName.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    private String extractHost(String endpoint) {
        // host:port/path
        String hostPort = endpoint.split("/")[0];
        return hostPort.split(":")[0];
    }

    private String extractPort(String endpoint) {
        String hostPort = endpoint.split("/")[0];
        String[] parts = hostPort.split(":");
        return parts.length > 1 ? parts[1] : "9090";
    }

    @Override
    public String getName() {
        return "GrpcMapConfigSource";
    }

    @Override
    public int getOrdinal() {
        return 1000; // Even higher priority
    }
}
