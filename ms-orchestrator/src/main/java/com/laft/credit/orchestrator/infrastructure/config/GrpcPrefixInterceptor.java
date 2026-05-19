package com.laft.credit.orchestrator.infrastructure.config;

import io.grpc.*;
import io.quarkus.grpc.GlobalInterceptor;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.ConfigProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@ApplicationScoped
@GlobalInterceptor
public class GrpcPrefixInterceptor implements ClientInterceptor {

    private Map<String, String> prefixMap = new HashMap<>();

    public GrpcPrefixInterceptor() {
        String mapValue = ConfigProvider.getConfig().getOptionalValue("grpc.client-server.map", String.class).orElse(null);
        if (mapValue != null) {
            Pattern pattern = Pattern.compile("'([^']+)':'([^']+)'");
            Matcher matcher = pattern.matcher(mapValue);
            while (matcher.find()) {
                String endpoint = matcher.group(2);
                if (endpoint.contains("/")) {
                    String prefix = endpoint.substring(endpoint.indexOf("/"));
                    prefixMap.put(matcher.group(1), prefix);
                }
            }
        }
    }

    @Override
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
            MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {

        String serviceName = method.getServiceName(); // e.g. dni.DniService
        String prefix = findPrefix(serviceName);

        if (prefix != null && !prefix.isEmpty()) {
            // Rewrite the method to include the prefix
            String newFullMethodName = prefix.substring(1) + "/" + method.getFullMethodName();
            MethodDescriptor<ReqT, RespT> newMethod = method.toBuilder()
                    .setFullMethodName(newFullMethodName)
                    .build();
            return next.newCall(newMethod, callOptions);
        }

        return next.newCall(method, callOptions);
    }

    private String findPrefix(String serviceName) {
        for (Map.Entry<String, String> entry : prefixMap.entrySet()) {
            if (serviceName.toLowerCase().contains(entry.getKey().toLowerCase())) {
                return entry.getValue();
            }
        }
        return null;
    }
}
