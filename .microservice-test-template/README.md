# Template de Configuration de Test pour Microservices

Ce dossier contient des templates pour configurer correctement les tests des microservices Spring Cloud.

## Problème résolu

Lors de l'exécution des tests, Spring Cloud Config et Eureka essaient de se connecter à des services qui ne sont pas disponibles pendant les tests, ce qui cause des erreurs de timeout ou de connexion.

## Solution

Pour chaque nouveau microservice, suivez ces étapes :

### 1. Créer le fichier de configuration de test

Créez le fichier suivant :
```
<service-name>/src/test/resources/application-test.properties
```

Copiez le contenu de `application-test.properties` dans ce fichier.

### 2. Mettre à jour la classe de test

Dans votre classe de test (ex: `<ServiceName>ApplicationTests.java`), ajoutez l'annotation `@ActiveProfiles("test")` :

```java
package com.sebti.<service-name>;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")  // <-- Ajoutez cette annotation
class <ServiceName>ApplicationTests {

    @Test
    void contextLoads() {
    }

}
```

### 3. Vérification

Exécutez les tests pour vérifier qu'ils passent sans erreur :
```bash
mvn test
```

## Configuration appliquée

Le fichier `application-test.properties` désactive :
- Spring Cloud Config Server (`spring.cloud.config.enabled=false`)
- Eureka Service Discovery (`eureka.client.enabled=false`)
- Bootstrap de Config Server (`spring.cloud.config.bootstrap.enabled=false`)

Et configure :
- Une base de données H2 en mémoire pour les tests
- Désactivation de la console H2 (non nécessaire en test)

## Services déjà configurés

- ✅ customer-service
- ✅ inventory-service

## Configuration Lombok (Important!)

Si vous utilisez Lombok avec `@Builder` ou d'autres annotations, assurez-vous que votre `pom.xml` contient :

1. **Dépendance Lombok avec version explicite** :
```xml
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <version>1.18.34</version>
    <scope>provided</scope>
</dependency>
```

2. **Configuration du plugin maven-compiler avec version** :
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <configuration>
        <annotationProcessorPaths>
            <path>
                <groupId>org.projectlombok</groupId>
                <artifactId>lombok</artifactId>
                <version>1.18.34</version>
            </path>
        </annotationProcessorPaths>
    </configuration>
</plugin>
```

**⚠️ Important** : La version doit être spécifiée dans la dépendance ET dans `annotationProcessorPaths`. Utilisez `<scope>provided</scope>` et non `<optional>true</optional>`.

## Notes

- Cette configuration n'affecte que les tests (profil "test")
- La configuration de production dans `application.properties` reste inchangée
- Les tests s'exécutent plus rapidement car ils n'essayent pas de se connecter aux services Cloud
- Voir `.microservice-template/` pour les templates de configuration Lombok et d'entités

