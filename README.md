# SeedGet — Fabric / Minecraft Java 26.3

Este é o **projeto-fonte inicial** do SeedGet, não um `.jar` compilado.

## O que já está incluído
- Estrutura de projeto Fabric para Minecraft 26.3.
- Mod marcado como client-side.
- Comando `/seedget` que confirma o carregamento do mod e explica a limitação de acesso à seed.

## O que ainda não está implementado
- Interface gráfica de seleção de estruturas.
- Busca por coordenadas de Trial Chambers, Ancient Cities, Strongholds etc.
- Reconhecimento de Bastion Treasure Room.
- Cálculo de estruturas a partir de uma seed conhecida.

Um mod instalado somente no cliente não pode garantir a leitura da seed privada de um servidor de terceiros. O projeto não tenta contornar permissões nem extrair dados privados do servidor.

## Requisitos de desenvolvimento
- Java 25
- Gradle 9.6.0
- Fabric Loader compatível com 26.3
- Fabric API 0.170.0+26.3

## Compilar
Abra a pasta no IntelliJ IDEA ou outro ambiente Gradle e execute:

```bash
gradle build
```

Se o Gradle/Loom indicar incompatibilidade de versão, atualize a versão do Loom e do wrapper conforme as recomendações oficiais do Fabric para Minecraft 26.3.

O `.jar` compilado, quando o build concluir, ficará em `build/libs/`.
