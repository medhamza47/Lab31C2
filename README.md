# TP 31 · Messagerie JSON et persistance MySQL

`docker compose up -d` démarre RabbitMQ et la base `testdb`.
Démarrer chaque application avec `mvn spring-boot:run` depuis son
dossier. Chaque producteur et consommateur est un projet Maven autonome.

- `POST http://localhost:8123/publish` accepte un JSON avec `message`.
  Le client consommateur sur 8223 journalise le message reçu.
- `POST http://localhost:8081/api/produce` accepte `userId` et
  `userName`. Le consommateur sur 8080 enregistre l’utilisateur dans
  MySQL. `GET http://localhost:8080/api/users` liste les enregistrements.
