#!/bin/bash

# Este script é um exemplo de como rodar a aplicação.
# O Dockerfile já define o ENTRYPOINT, mas este script pode ser usado
# para adicionar variáveis de ambiente ou comandos de pré-execução.

echo "Iniciando a API Hospitalar..."

# O Render pode injetar a porta via variável de ambiente PORT
# O Spark Java usa 4567 por padrão, mas pode ser configurado via código
# ou variável de ambiente. Para simplicidade, vamos manter a porta 4567
# e confiar na configuração do Render.

java -jar hospital-api.jar
