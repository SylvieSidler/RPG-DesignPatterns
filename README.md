# TP MOCI - RPG

- [TP MOCI](#tp-moci---rpg)
    - [Partie 1](#partie-1---mise-en-place-des-personnages-et-interactions-de-base)
        - [Singleton](#singleton)
        - [Factory Method](#factory-method) 
        - [Prototype](#prototype)
        - [Builder](#builder)
        - [Visiteur](#visiteur)
    - [Partie 2](#partie-2---gestion-avancée-des-personnages)
        - [Strategy](#strategy)
        - [Observer](#observer) 
    - [Partie 3](#partie-3---extension-et-amélioration-du-jeu)
        - [Strategy](#strategy)
        - [Observer](#observer) 
    - [Partie 4](#partie-4---gestion-des-actions-du-jeu-avec-le-pattern-comman)
        - [Facade](#facade)
        - [Command](#command) 
        - [Invoker](#invoker)
        - [Client](#client) 
    - [Partie 5](#partie-5---exemple-de-pattern-state-pour-un-rpg)
        - [State interface](#stateinterface)
        - [Concrete states](#concretestate)
        - [Context class](#contextclass) 
- [Livrables](#livrables)

## Partie 1 - Mise en place des personnages et interactions de base
#### Singleton (Creational)
Le pattern Singleton garantit qu'une et une seule instance de `GameConfiguration` existe à tout moment. Cette instance centralise les paramètres globaux du jeu, comme le niveau de difficulté et la taille maximale des équipes.

`GameConfiguration` fournit un accès centralisé aux paramètres du jeu, évitant les incohérences.
Le singleton permet donc d'assurer une gestion uniforme des paramètres globaux sans duplication.

#### Factory Method (Creational)
L'interface `CharacterCreator` définit une méthode `createCharacter()`, implémentée par des factories concrètes : `WarriorCreator`, `WizardCreator` et `HealerCreator`.

Cette méthode simplifie la création de différents types de personnages en encapsulant la logique de création.
On peut donc ajouter de nouveaux types de personnages sans avoir à modifier le code déjà existant : il suffirait de rajouter une nouvelle implémentation de `CharacterCreator`.

#### Prototype (Creational)
Il s'agit de l'utilisation du clonage depuis l'interface `Prototype` pour créer des équipes types. Une équipe prototype est initialisée une fois, puis d'appeler sa méthode `clone()` pour créer d'autres équipes similaires. 
Les joueurs formant ces nouvelles équipes sont également clonés de l'équipe initiale pour obtenir des clones de l'équipe initiale.

Cela facilite la réutilisation et la création rapide d'équipes homogènes, ainsi on évite de recréer manuellement des structures similaires.

#### Builder (Creational)
Le Builder permet de créer des équipes en ajoutant des personnages au builder.
Une fois le build de l'équipe finit, on peut récupérer l'équipe construite avec `build()`.

Le builder offre une flexibilité maximale pour personnaliser les équipes et simplifier leur création qui serait plus complexe avec de multiples options.

#### Visiteur (Behavioral)
Les visiteurs `BuffVisitor`, `DamageVisitor` et `HealVisitor` effectuent des opérations sur des personnages, modifiant leurs attributs en fonction de leurs types.
Par exemple l'attribut particulier `Strength` d'un personnage `Warrior` permet de savoir combien de dégats seront infligés.

Il est donc possible d'ajouter de nouvelles opérations sans modifier les classes des personnages. Ajout de fonctionnalités sans perturber les implémentations existantes.

## Partie 2 - Gestion avancée des personnages
#### Strategy (Behavioral)
Chaque personnage peut adopter différentes stratégies de combat (agressive, défensive, neutre), influençant les dégâts infligés et reçus. Les stratégies sont interchangeables dynamiquement.
Avec une stratégie aggressive, les dégats infligés et reçus sont mlultipliés par 2 tandis qu'ils sont divisés par 2 pour une stratégie défensive.

Cela permet de s'adaptable aux besoins du joueur et de modifier les comportements des personnages sans les changer eux-mêmes directement.
#### Observer (Behavioral)
Les personnages notifient des observateurs pour vérifier si il ont été affectés par un événement comme un Level Up ou une Mort.

Gérer des interactions complexes basées sur des événements de jeu.
Découple les composants pour une réactivité à des événements sans dépendances directes.

## Partie 3 - Extension et amélioration du jeu
#### Decorateur (Structural)
Les décorateurs permettent d'ajouter des améliorations comme une armure ou l'invincibilité.
Il s'agit d'une extension de la classe GameCharacter.

## Partie 4 - Gestion des actions du jeu avec le pattern Comman
#### Facade (Structural)
Le pattern Facade est utilisé pour fournir une interface simplifiée pour gérer les interactions complexes du jeu. Une classe GameFacade encapsule des opérations telles que l'ajout ou la suppression d'équipes, la gestion des attaques (1v1), et l'application de buffs ou de soins aux équipes.

Il permet de masquer la complexité sous-jacente et simplifie l'interaction avec les différents composants du jeu.

Ainsi que de réduire le couplage entre les composants en fournissant une interface unifiée et intuitive.

#### Command (Behavioral)
Les actions des personnages sont encapsulées dans des commandes avec une interface Command. Chaque commande implémente `execute()` et `undo()`.
- Rôle dans l'architecture : Centralise la gestion des actions pour une meilleure flexibilité.
- Problème résolu : Permet de gérer des actions complexes de manière modulaire et extensible.

#### Invoker
Le GameInvoker exécute les commandes et peut conserver un historique pour permettre des annulations.

Il permet l'ochestration des actions des personnages et simplifie l'exécution et le suivi des actions.

#### Client 
Le client correspond à l'interface utilisateur ou le système de contrôle qui crée des objets Command en fonction des entrées du joueur.
Ainsi, la classe correspondante ici est la classe `Main.java` qui implémente un rapide exemple de ce qu'un client pourrait exécuter par l'intermédiaire de l'interface utilisateur.

## Partie 5 - Exemple de Pattern State pour un RPG
Les comportements des personnages changent en fonction de leur état (état mort, blessé, effrayé). Chaque état implémente une interface commune State.

Permet d'externaliser les logiques d'état pour une meilleure organisation et évolutivité.
Simplifie aussi la gestion des transitions et évite des structures conditionnelles complexes.

# Livrables 
- [ ] [Rapport](./README.md)
- [ ] [Code Source complet](./src/main/java/eu/telecomnancy/rpg/)
- [ ] [Diagramme UML !](./rpg.puml)
- [ ] [Tests unitaires](./src/test/java/eu/telecomnancy/rpg/)
