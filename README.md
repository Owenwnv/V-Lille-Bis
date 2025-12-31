# Projet COO – Système de Location de Vélos type V'Lille

## 1. Équipe

- **KASSA BEGHDOUCHE Abderazak**
- **WANAVERBECQUE Owen**


## 2. Sujet du projet

Ce projet consiste à concevoir et implémenter un logiciel simulant un système de location de vélos inspiré du service V’Lille.  
L’application gère un réseau de stations, la location, l’usure des vélos, les réparations, les vols et la redistribution du parc selon l’état du réseau et la fréquentation.


## 3. Schéma d’architecture (UML)

Lien UML :  
https://lucid.app/lucidchart/1f97918c-2d3a-49a9-adfe-883b3c58b372/edit?viewport_loc=-6507%2C-2065%2C12505%2C4621%2C0_0&invitationId=inv_8d353267-9cd3-47a7-9d2e-07d1c684c26e

[PDF UML](/UML.pdf)


## 4. Architecture et Design Patterns

Ce projet met en œuvre plusieurs design patterns afin de garantir une structure cohérente, maintenable et extensible.


**Decorator :**  
Ajout d’accessoires aux vélos (`Basket`, `LuggageRack`) sans modifier les classes existantes.  
Le vélo est enveloppé dans un décorateur permettant d’étendre son comportement.

**Observer :**  
Les stations notifient automatiquement le centre de contrôle lors des ajouts, retraits ou locations.  
Le `ControlCenter` supervise le réseau sans dépendance directe au fonctionnement interne des stations.

**Strategy :**  
La redistribution des vélos est gérée via `RedistributionStrategy`.  
L’implémentation actuelle (`SimpleRedistributionStrategy`) peut être remplacée sans modifier le code métier.

**State (cycle de vie du vélo) :**  
Un vélo évolue entre différents états (`AVAILABLE`, `RENTED`, `BROKEN`, `UNDER_REPAIR`, `STOLEN`).  
Les transitions sont gérées via `onRented()`, `onTimeIntervalPassed()` et `onStolen()`.

**Singleton :**
Le `ControlCenter` est implémenté en tant que Singleton pour garantir un point d'accès unique et centralisé à la gestion de l'ensemble du réseau de stations.

**Polymorphisme:**  
Tous les objets louables implémentent `Rentable`, permettant une utilisation uniforme sans test de type.


## 5. HowTo : compilation, exécution, documentation, jar et tests

Toutes les commandes suivantes sont à exécuter à la racine du projet.

**Compilation:**
`make build`

**Exécution:**
`make run`

**Exécution des tests:**
`make test`

**Génération de la javadoc:**
`make doc`

**Nettoyage:**
`make clean`
