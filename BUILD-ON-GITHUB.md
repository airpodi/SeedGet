# Como compilar o SeedGet sem instalar IntelliJ ou Java no seu PC

1. Entre em https://github.com e faça login.
2. Crie um repositório novo chamado `SeedGet` (pode ser público ou privado).
3. Extraia este ZIP no computador.
4. No repositório, use **Add file > Upload files** e envie o conteúdo da pasta extraída.
   - Inclua também a pasta oculta `.github` e o arquivo `.github/workflows/build.yml`.
   - Se o navegador não mostrar `.github`, ative a exibição de itens ocultos no Explorador de Arquivos.
5. Clique em **Commit changes**.
6. Abra a aba **Actions** do repositório. O workflow `Build SeedGet` deve iniciar.
7. Quando terminar com sucesso, abra a execução e baixe o artefato `SeedGet-build` na seção **Artifacts**.

Se a compilação falhar, abra a execução e copie a parte vermelha do log para pedir ajuda.

Observação: o arquivo gerado nesta etapa é apenas o protótipo com o comando `/seedget`. O localizador real de estruturas ainda não foi implementado. O mod não revela seeds privadas de servidores de terceiros.
