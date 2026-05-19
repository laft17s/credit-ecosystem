FROM node:22-slim

WORKDIR /app

# Instalar pnpm y herramientas básicas
RUN npm install -g pnpm@9

# Copiar archivos de configuración de dependencias
COPY package.json pnpm-lock.yaml .npmrc ./

# Instalar dependencias con el linker 'hoisted' para evitar problemas de symlinks
RUN pnpm install --frozen-lockfile

# El resto de los archivos se montarán por volumen para desarrollo, 
# o se pueden copiar para producción.
COPY . .

# Exponer el puerto de Angular
EXPOSE 4200

# Comando para iniciar con poll para detectar cambios en volúmenes Docker
CMD ["pnpm", "run", "start", "--host", "0.0.0.0", "--disable-host-check"]
