# Deploy - Inovar Barbearia

## Arquitetura

- Java 17
- Maven / WAR
- Tomcat 10.1
- Docker
- MySQL (Railway)
- Render ou Railway para hospedar o container
- Brevo API HTTPS para e-mails transacionais

## Variaveis de ambiente

### Banco de dados
- `DB_URL`: URL JDBC completa, por exemplo `jdbc:mysql://HOST:PORT/BANCO?serverTimezone=UTC`
- `DB_USER`: usuario do MySQL
- `DB_PASSWORD`: senha do MySQL

### E-mail / Brevo
- `BREVO_API_KEY`: chave da API transacional do Brevo
- `MAIL_FROM`: remetente previamente autenticado/verificado no Brevo
- `MAIL_FROM_NAME`: nome exibido (opcional; padrao Inovar Barbearia)
- `APP_BASE_URL`: URL publica da aplicacao, sem barra no final. Ex.: `https://seu-servico.onrender.com`

Nunca coloque valores reais dessas variaveis no GitHub. Configure-as no painel do servico de hospedagem.

## Build local

Requer Docker:
`docker build -t inovar-barbearia .`

Ou Maven + JDK 17:
`mvn clean package`

O WAR gerado e `target/ROOT.war`.

## Railway

1. Crie um projeto e adicione um servico MySQL.
2. Importe `barbearia_melhorado.sql` no banco MySQL.
3. Crie um servico a partir do repositorio GitHub (ou envie o codigo).
4. Selecione builder Dockerfile.
5. Configure `DB_URL`, `DB_USER`, `DB_PASSWORD`, `BREVO_API_KEY`, `MAIL_FROM`, `MAIL_FROM_NAME` e `APP_BASE_URL`. No Render, `DB_URL` deve usar o host e a porta do TCP Proxy publico do Railway.
6. Gere um dominio publico para o servico web.
7. Para `DB_URL`, use o host/porta TCP publico do MySQL se a aplicacao estiver fora da rede privada Railway. Se ambos estiverem no mesmo projeto Railway, prefira host e porta privados e configure os valores JDBC correspondentes.

## Render

1. Crie um Web Service conectado ao repositorio.
2. Selecione ambiente Docker.
3. Configure as mesmas variaveis de ambiente.
4. Se o MySQL estiver no Railway, use o endpoint TCP publico do Railway em `DB_URL`.
5. Configure `APP_BASE_URL` com a URL HTTPS gerada pelo Render.

## Brevo

1. Valide um dominio ou remetente no Brevo.
2. Gere uma chave de API (API key).
3. Configure `BREVO_API_KEY` e `MAIL_FROM` na hospedagem.
4. Teste a recuperacao de senha e confira os logs da aplicacao e os registros de transacao no Brevo.

## Observacoes importantes

- O Tomcat 10.1 implementa Jakarta Servlet 6 / JSP 3.1, mas nao implementa a plataforma Jakarta EE completa. O projeto foi preparado para usar Servlets, JSP, JSTL, JDBC e BCrypt; os arquivos de exemplo REST/JAX-RS que nao eram usados foram retirados.
- A importacao SQL deve ser feita em MySQL 8.0+.
- Antes de producao, revise os formularios que alteram dados via GET, habilite HTTPS e mantenha backups do banco.
- Nao use as credenciais locais padrao em producao.
