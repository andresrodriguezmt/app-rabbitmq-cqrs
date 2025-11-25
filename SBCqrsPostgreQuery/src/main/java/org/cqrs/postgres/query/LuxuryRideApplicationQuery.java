package org.cqrs.postgres.query;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;


@SpringBootApplication
@EnableMongoRepositories
public class LuxuryRideApplicationQuery {
    public static void main(String[] args) {
        SpringApplication.run(LuxuryRideApplicationQuery.class, args);
    }
}