# ACVL

Ce projet est un jeu d'aventures basé sur des combats au tour par tour, de l'exploration et de la résolution d'énigmes. Le joueur incarne un héros qui doit naviguer à travers des salles générées aléatoirement, combattre des ennemis, collecter des objets pour devenir plus fort, et résoudre des énigmes pour atteindre le trésor final.
Ce projet a été contruit avec Gradle.

## Fonctionnalités principales

- **Combat au tour par tour** : Le héros combat des ennemis avec la possibilité de les faire fuir ou de les vaincre grâce à ses statistiques.
- **Système de crafting** : Fabriquez des armes, outils et équipements (comme des épées ou boucliers), avec différents niveaux d'amélioration.
- **Inventaire limité** : Le héros possède un sac avec un poids et un nombre d'emplacements limités pour stocker les objets récupérés.
- **Statistiques du héros** : Points de vie (PV), Force (pour vaincre les ennemis), Intelligence (pour résoudre des énigmes), Charisme (pour effrayer les monstres).
- **Exploration de salles** : Des salles aléatoires avec des monstres, du crafting, des coffres ou des énigmes.
- **Salles de boss et trésor** : Une salle finale avec un boss à vaincre et une énigme ultime à résoudre pour remporter le trésor.

## Prérequis

Assurez-vous d'avoir installé les éléments suivants sur votre machine :

- [Java JDK](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) (version 11 ou supérieure)
- [Gradle](https://gradle.org/install/) (version 7.0 ou supérieure)

## Compilation

Pour compiler le projet, exécutez la commande suivante dans le répertoire racine du projet :

```bash
gradle build
```

Cela générera les fichiers compilés et exécutera les tests unitaires.

## Exécution

Pour exécuter l'application, utilisez la commande suivante :

```bash
gradle run
```

L'application commencera à s'exécuter et vous pourrez interagir avec elle via la console. La classe principale exécutée est `acvl.App`.

## Tests

Pour exécuter les tests unitaires avec JUnit, lancez :

```bash
gradle test
```

Les rapports de tests sont générés dans `build/reports/tests/test/index.html`.

## Structure du projet

```
app
├───bin
├───build
├───src
│   ├───main
│   │   └───java
│   │       └───acvl
│   │           ├───controllers
│   │           ├───model
│   │           │   ├───equipement
│   │           │   └───salles
│   │           └───view
│   └───test
│       └───java
│           └───acvl
```

- **`controllers`** : Gère la logique et les actions du jeu.
- **`model`** : Contient les modèles de données, notamment les statistiques du héros, les ennemis et les objets (équipement).
- **`view`** : Gestion de l'interface utilisateur, y compris l'affichage des salles et des combats.
- **`equipement`** : Contient les objets d'équipement, comme les armes et les armures.
- **`salles`** : Définit les différentes salles que le héros peut explorer (monstre, trésor, crafting, etc.).

## Développement à venir

- **Interface graphique** : Affichage d'une salle à la fois avec un système de déplacement via `ZQSD`.
- **Interactions** : Résolution d'énigmes et combats au tour par tour avec des clics à la souris.

## Ressources supplémentaires

- [Documentation de Gradle](https://docs.gradle.org/7.0/userguide/userguide.html)
- [JUnit](https://junit.org/junit4/)
