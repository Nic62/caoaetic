# Sabonaria Aurora: Impressão de etiquetas (DEMO)

Conversão do aplicativo fornecido: **servidor em Java 17**, mantendo a interface HTML/CSS/JavaScript de impressão e seus três modelos (chão, plataforma, WH180). O banco original foi substituído por 14 linhas fictícias em `banco_embutido.csv`.

## Publicar no Render
1. Extraia os arquivos do ZIP e coloque **todos na raiz** de um repositório dedicado no GitHub.
2. Render: New > Blueprint e selecione o repositório (ou New > Web Service, Runtime **Docker**).
3. O Dockerfile compila e inicia o Java 17. Não use `yarn`, `npm`, `package.json`, Python ou Streamlit.
4. Health check: `/health`. O Render fornece a variável `PORT`.

## Testar
Pesquise `SB-A001`, `SB-L002` ou `SB-P003`, selecione o modelo de etiqueta e abra a prévia de impressão. Os dados de exemplo não representam nenhuma empresa real.

## Observações
- A interface de impressão continua em JavaScript no navegador; Java 17 serve a página e lê o CSV. Isso preserva os formatos e recursos do app original, não é uma reimplementação 100% Java do desenho das etiquetas.
- O CSV é **somente leitura** no servidor. Cadastros manuais e importações realizados no navegador usam o armazenamento local do navegador, conforme a interface original.
- Impressão física, dimensões e bibliotecas externas de QR/Excel precisam ser verificadas no navegador e impressora de destino. O QR e o suporte XLSX do app original usam bibliotecas CDN e exigem internet.
- Para a apresentação, use uma janela anônima/perfil novo para evitar cadastros reais salvos anteriormente no navegador.
- Não utilizar dados reais ou informações pessoais. O código é um protótipo demonstrativo, não um produto homologado.

## Alteração adicional
CLASSIF com `producao_dia+producao_noite` é exibida como `producao dia / producao noite`. Modelo `YPE` usa logo demonstrativo Sabão Ypê; demais modelos usam Sabão Aurora. Logotipos ilustrativos gerados com Microsoft Copilot.
