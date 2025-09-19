package it.aruba.gestore.notifiche.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.CollectionOptions;

import jakarta.annotation.PostConstruct;

@Configuration
public class MongoConfig {

    private final MongoTemplate mongoTemplate;

    public MongoConfig(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @PostConstruct
    public void init() {
        if (!mongoTemplate.collectionExists("notifiche")) {
            mongoTemplate.createCollection(
                "notifiche",
                CollectionOptions.empty()
                .capped()
                .size(5242880)     
                .maxDocuments(5000)
            );
        }
    }
}
