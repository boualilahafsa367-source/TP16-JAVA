# TP 16 : Maîtriser les Annotations en Java

## 1. Introduction

Ce TP a pour objectif de découvrir et de maîtriser les annotations en Java. Les annotations permettent d'ajouter des informations supplémentaires aux classes, aux méthodes et aux attributs afin de faciliter leur utilisation, leur documentation et leur traitement.

Au cours de ce travail pratique, nous avons étudié les annotations standard de Java, puis créé nos propres annotations personnalisées. Nous avons également utilisé l'API Reflection pour accéder aux annotations pendant l'exécution du programme.

Enfin, nous avons réalisé un système de validation des données à l'aide des annotations `@NotNull` et `@Length`, ainsi qu'un mécanisme de journalisation permettant de mesurer la durée d'exécution d'une méthode.

## 2. Structure du projet

Le projet a été créé sous le nom `AnnotationsLab` dans Visual Studio Code. Les fichiers ont été organisés dans deux packages afin de séparer les annotations générales des composants de validation.

### Arborescence du projet

```text
AnnotationsLab/
│
├── src/
│   └── com/
│       └── example/
│           └── annotations/
│               ├── StandardAnnotationsDemo.java
│               ├── Author.java
│               ├── AnnotatedClass.java
│               ├── AnnotationProcessor.java
│               ├── Log.java
│               ├── Bug.java
│               ├── Bugs.java
│               ├── BuggyClass.java
│               ├── Loggable.java
│               ├── LoggerProxy.java
│               │
│               └── validation/
│                   ├── NotNull.java
│                   ├── Length.java
│                   ├── Utilisateur.java
│                   ├── Validateur.java
│                   └── ValidationTest.java
│
└── out/
    └── Fichiers compilés (.class)
```

Le package `com.example.annotations` contient les annotations personnalisées, les classes de démonstration et le processeur chargé de lire les annotations.

Le sous-package `com.example.annotations.validation` contient les annotations de validation, la classe représentant un utilisateur, le moteur de validation et la classe de test.

Le dossier `out` contient les fichiers `.class` générés après la compilation des fichiers Java.

## 3. Présentation et exécution du travail réalisé

### Exécution 1 : Exploration des annotations standard

**Fichier : `StandardAnnotationsDemo.java`**

Dans cette première partie, nous avons découvert trois annotations standard fournies par Java :

- `@Deprecated` : indique qu'une méthode est obsolète.
- `@Override` : vérifie qu'une méthode redéfinit correctement une méthode héritée.
- `@SuppressWarnings` : permet de supprimer certains avertissements du compilateur.

La classe `StandardAnnotationsDemo` contient une méthode obsolète appelée `ancienneMethode()` et une méthode `toString()` redéfinie avec `@Override`.

Dans la méthode `main()`, nous avons créé un objet, appelé la méthode obsolète et affiché l'objet dans le terminal.

**Exécution :**

<img width="428" height="129" alt="image" src="https://github.com/user-attachments/assets/dc232ce2-f6bb-4e25-8e59-6794d5d67a91" />


Cette exécution montre que la méthode annotée avec `@Deprecated` peut toujours être utilisée, mais que son utilisation génère un avertissement. Elle permet également de vérifier le fonctionnement de `@Override` lors de la redéfinition de la méthode `toString()`.

### Exécution 2 : Création et utilisation de l'annotation personnalisée @Author

**Fichiers : `Author.java` et `AnnotatedClass.java`**

Dans cette partie, nous avons créé notre première annotation personnalisée appelée `@Author`.

Le fichier `Author.java` définit deux attributs :

- `name` : représente le nom de l'auteur.
- `date` : représente la date de création.

Nous avons utilisé `@Retention(RetentionPolicy.RUNTIME)` pour rendre cette annotation accessible pendant l'exécution et `@Target(ElementType.TYPE)` pour limiter son utilisation aux classes et aux interfaces.

Ensuite, dans `AnnotatedClass.java`, nous avons appliqué l'annotation avec les valeurs suivantes :

- Nom : Jean Dupont.
- Date : 2024-05-20.

La méthode `afficherInfo()` permet d'afficher un message pour confirmer l'exécution de la classe annotée.

**Exécution :**

<img width="418" height="130" alt="image" src="https://github.com/user-attachments/assets/f2a4bc81-1629-477b-8a4e-60b373b752eb" />


Cette exécution confirme que la classe annotée fonctionne normalement. Les informations de l'annotation ne sont pas affichées automatiquement : elles doivent être récupérées par un programme utilisant la réflexion.

### Exécution 3 : Traitement des annotations par réflexion

**Fichiers : `AnnotationProcessor.java`, `Author.java`, `AnnotatedClass.java` et `Log.java`**

Dans cette partie, nous avons utilisé l'API Reflection de Java pour lire les annotations pendant l'exécution.

Le fichier `Log.java` définit une annotation personnalisée destinée aux méthodes. Elle contient deux attributs : `message` et `verbose`.

Dans `AnnotatedClass.java`, nous avons ajouté la méthode `init()` et nous lui avons appliqué l'annotation `@Log` avec le message « Initialisation » et la valeur `true` pour l'attribut `verbose`.

Le fichier `AnnotationProcessor.java` permet de :

- Vérifier la présence de l'annotation `@Author`.
- Récupérer le nom et la date de l'auteur.
- Parcourir les méthodes de la classe.
- Détecter les méthodes annotées avec `@Log`.
- Afficher les informations contenues dans cette annotation.

**Exécution :**

<img width="436" height="257" alt="image" src="https://github.com/user-attachments/assets/7c5f3cfb-8c50-4866-95a5-df03d8172ef0" />

Cette exécution montre que les annotations personnalisées peuvent être récupérées dynamiquement grâce à la réflexion. Le processeur identifie les annotations présentes sur la classe et sur ses méthodes, puis affiche leurs valeurs.

### Exécution 4 : Création et traitement des annotations répétables

**Fichiers : `Bug.java`, `Bugs.java` et `BuggyClass.java`**

Dans cette partie, nous avons découvert le mécanisme des annotations répétables grâce à `@Repeatable`.

Le fichier `Bug.java` définit une annotation permettant de décrire un bug avec trois informations :

- `id` : identifiant du bug.
- `description` : description du problème.
- `status` : état du bug, avec la valeur par défaut `OPEN`.

Le fichier `Bugs.java` représente l'annotation conteneur. Il contient un tableau d'annotations `Bug`.

Ensuite, dans `BuggyClass.java`, nous avons appliqué deux annotations `@Bug` sur une même classe :

- Le premier bug possède l'identifiant 1001 et le statut FIXED.
- Le deuxième bug possède l'identifiant 1002 et le statut OPEN.

Le traitement est réalisé par la méthode `processBugs()` de `AnnotationProcessor.java`, qui utilise `getAnnotationsByType()` pour récupérer toutes les annotations répétables.

**Exécution :**
<img width="445" height="246" alt="image" src="https://github.com/user-attachments/assets/3785dd52-0082-43cf-8172-83c98a607420" />


Cette exécution permet de vérifier que Java peut gérer plusieurs annotations de même type sur une seule classe et que la réflexion permet de récupérer toutes leurs informations.

### Exécution 5 : Journalisation avancée avec @Loggable

**Fichiers : `Loggable.java`, `LoggerProxy.java` et `AnnotatedClass.java`**

Dans cette partie, nous avons créé une annotation personnalisée appelée `@Loggable`, destinée à identifier les méthodes dont nous voulons suivre l'exécution.

Le fichier `Loggable.java` définit l'annotation avec un attribut `prefix`, qui permet de personnaliser le préfixe des messages affichés.

Dans `AnnotatedClass.java`, nous avons ajouté la méthode `effectuerTraitement()`. Cette méthode réalise un calcul et affiche son résultat. Elle est annotée avec `@Loggable(prefix = "TRAITEMENT")`.

Le fichier `LoggerProxy.java` utilise la réflexion pour rechercher cette méthode, vérifier la présence de l'annotation et l'appeler avec `method.invoke()`.

Il mesure également le temps avant et après l'appel afin de calculer la durée d'exécution en millisecondes. L'heure de l'appel est récupérée avec `LocalDateTime.now()`.

**Exécution :**

<img width="442" height="154" alt="image" src="https://github.com/user-attachments/assets/25c7d72c-f4b5-4852-86c1-d314523b2fc1" />


L'heure et la durée affichées peuvent varier selon le moment de l'exécution et les performances de l'ordinateur.

Cette exécution permet de vérifier le fonctionnement de l'annotation `@Loggable`, l'appel d'une méthode par réflexion et la mesure de sa durée d'exécution.

### Exécution 6 : Création des annotations de validation

**Fichiers : `NotNull.java` et `Length.java`**

Dans cette partie, nous avons créé deux annotations personnalisées destinées à définir des règles de validation pour les attributs d'une classe.

Le fichier `NotNull.java` définit l'annotation `@NotNull`, qui permet d'indiquer qu'un champ ne doit pas contenir la valeur `null`.

Le fichier `Length.java` définit l'annotation `@Length`, qui permet de préciser une longueur minimale et une longueur maximale pour une chaîne de caractères.

Ces annotations utilisent `@Retention(RetentionPolicy.RUNTIME)` afin de pouvoir être lues pendant l'exécution et `@Target(ElementType.FIELD)` pour limiter leur application aux attributs.

Ces deux fichiers ne possèdent pas de méthode `main()`. Ils seront utilisés dans la classe `Utilisateur.java` et traités par le validateur.


### Exécution 7 : Création du modèle Utilisateur et du moteur de validation

**Fichiers : `Utilisateur.java` et `Validateur.java`**

Dans cette partie, nous avons créé une classe `Utilisateur` contenant trois attributs privés :

- `nom` : obligatoire et limité entre 3 et 50 caractères.
- `email` : obligatoire.
- `motDePasse` : doit contenir au minimum 8 caractères.

Nous avons appliqué les annotations `@NotNull` et `@Length` directement sur les attributs concernés.

Ensuite, nous avons développé la classe `Validateur.java`. Elle utilise la réflexion pour parcourir les attributs de l'objet, récupérer leurs valeurs et vérifier les règles définies par les annotations.

Les erreurs détectées sont enregistrées dans une liste de chaînes de caractères et retournées à la fin de la validation.



### Exécution 8 : Test du système de validation

**Fichier : `ValidationTest.java`**

Dans cette dernière partie, nous avons créé une classe de test pour vérifier le fonctionnement du moteur de validation.

Trois scénarios ont été réalisés :

**Cas 1 : Utilisateur valide**

L'utilisateur possède un nom, un email et un mot de passe respectant les règles définies. Aucune erreur n'est détectée.

**Cas 2 : Nom trop court**

L'utilisateur possède le nom « Al », qui ne respecte pas la longueur minimale de trois caractères. Le validateur détecte une erreur concernant le champ `nom`.

**Cas 3 : Email nul**

L'utilisateur possède un email ayant la valeur `null`. Le validateur détecte une violation de la règle `@NotNull`.

**Exécution :**

<img width="415" height="150" alt="image" src="https://github.com/user-attachments/assets/6736c3d3-76fc-44fe-9c40-184b47bb6ef0" />


Cette exécution confirme que le moteur de validation fonctionne correctement. Il accepte les données valides et détecte les erreurs lorsque les contraintes définies par les annotations ne sont pas respectées.

## 4. Conclusion

Ce TP nous a permis de comprendre le fonctionnement des annotations en Java et leur importance dans l'organisation et le traitement des programmes.

Nous avons appris à utiliser les annotations standard, à créer des annotations personnalisées et à récupérer leurs informations grâce à l'API Reflection.

Nous avons également découvert les annotations répétables avec `@Repeatable` et développé un système de validation de données à l'aide des annotations `@NotNull` et `@Length`.

Enfin, la création de `@Loggable` nous a permis de comprendre comment la réflexion peut être utilisée pour rechercher et appeler une méthode tout en mesurant sa durée d'exécution.

Ainsi, ce travail pratique nous a permis de mettre en application plusieurs concepts avancés de Java et de mieux comprendre l'utilisation des annotations dans le développement d'applications.
