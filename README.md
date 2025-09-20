# Gestore Destinatari e Richieste 

Questo progetto avvia un ambiente di microservizi basato su **Spring Boot**, **MySQL**, **MongoDB** e **Kafka**, orchestrato con Docker Compose.  

## Servizi inclusi

- **MySQL (db)**
  - Database relazionale per il servizio **Gestore Destinatari**
  - Porta esposta: `3306`


- **Gestore Destinatari (destinatari) **
  - Microservizio Spring Boot per la gestione dei destinatari
  - Porta esposta: `8081`
  - Connessione a MySQL tramite variabili d’ambiente

- **MongoDB (`mongo`)**
  - Database NoSQL per i servizi che gestiscono le richieste
  - Porta esposta: `27017`
  - Database iniziale: `gestore_richieste`

- **Kafka (`kafka`)**
  - Broker Kafka (Bitnami, modalità KRaft)
  - Porta esterna: `9092`  
  - Utilizzato per la comunicazione asincrona tra microservizi

- **Gestore Richieste (`gestore-richieste`)**
  - Microservizio Spring Boot per la gestione delle richieste
  - Porta esposta: `8082`
  - Connessione a MongoDB e Kafka
  - Comunica con **Gestore Destinatari**

- **Gestore Notifiche (`gestore-notifiche`)**
  - Microservizio Spring Boot per la gestione delle notifiche
  - Porta esposta: `8083`
  - Connessione a MongoDB e Kafka

## Avvio del progetto

# Spostarsi nella cartella di ogni modulo e fare una build
Clonare il repository e posizionarsi nella directory principale:

cd core
./mvnw clean install

cd ../gestore-destinatari
./mvnw clean install

cd ../gestore-richieste
./mvnw clean install

cd ../gestore-notifiche
./mvnw clean install

Clonare il repository e posizionarsi nella directory principale:

docker-compose up -d --build

