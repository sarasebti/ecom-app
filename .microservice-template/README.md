# Template de Configuration pour Nouveaux Microservices

Ce dossier contient des templates et configurations à utiliser lors de la création de nouveaux microservices.

## Fichiers disponibles

### 1. `pom-lombok-config.xml`
Configuration Lombok complète pour le `pom.xml`. Assurez-vous de :
- Spécifier la version de Lombok dans la dépendance
- Configurer `annotationProcessorPaths` avec la version dans le plugin maven-compiler
- Utiliser `<scope>provided</scope>` et non `<optional>true</optional>`

### 2. `Entity-template.java`
Template pour créer des entités JPA avec Lombok. L'ordre des annotations est important :
1. `@NoArgsConstructor`
2. `@AllArgsConstructor`
3. `@Getter`
4. `@Setter`
5. `@Builder`
6. `@ToString`

## Checklist pour un nouveau microservice

- [ ] Configurer Lombok dans `pom.xml` (voir `pom-lombok-config.xml`)
- [ ] Créer `src/test/resources/application-test.properties` (voir `.microservice-test-template/`)
- [ ] Ajouter `@ActiveProfiles("test")` à la classe de test
- [ ] Vérifier que les entités utilisent les bonnes annotations Lombok dans le bon ordre
- [ ] Tester la compilation : `mvn clean compile`
- [ ] Tester les tests : `mvn test`

## Problèmes courants

### Erreur: "cannot find symbol: method builder()"
**Solution** : Vérifiez que Lombok est correctement configuré dans `pom.xml` avec la version dans `annotationProcessorPaths`.

### Erreur: Timeout lors des tests
**Solution** : Créez `application-test.properties` et ajoutez `@ActiveProfiles("test")` à la classe de test.

### Erreur: Lombok ne génère pas les méthodes
**Solution** : 
1. Vérifiez que l'IDE a le plugin Lombok installé
2. Vérifiez que `maven-compiler-plugin` a `annotationProcessorPaths` configuré
3. Exécutez `mvn clean compile` pour forcer la recompilation




