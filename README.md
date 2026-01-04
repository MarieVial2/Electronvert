+++++++++++++++++++++++++++++++++++++++++++
Projet Saé Java : Electronvert
+++++++++++++++++++++++++++++++++++++++++



0. CONTEXTE DU PROJET 
----------------------------------
Electronvert est un fournisseur d'électricité qui souhaitait développer un système de facturation accessible pour ses clients. Il souhaitait avoir accès à une interface pour ses utilisateurs (clients et ses administrateurs) afin de gérer les informations des consommations et sur ses clients.
Dans le cadre de la Saé de Java de l'année spéciale du BUT informatique de l'IUT Lyon 1, nous devions réaliser ce système.

Réalisateurs du projet :
- Changmei Ke
- Jounaïd Mazni
- Marie Vial




1. PRÉSENTATION DU PROJET
--------------------------------------

Ce projet Java consiste en un système de facturation de la consommation d’électricité, destiné à être utilisé par des clients et des administrateurs.

Le système permet :
- aux clients de s’inscrire et de se connecter
- aux clients de consulter leur consommation d’électricité (uniquement pour l'utilisateur "test" avec le mot de passe "test" pour le moment)
- aux clients de consulter leurs factures (uniquement pour l'utilisateur "test" avec le mot de passe "test" pour le moment)
- aux administrateurs de gérer les utilisateurs (clients et administrateurs)
- aux administrateurs de modifier les informations des clients

Les fonctionnalités suivantes seront bientôt disponibles :
- les clients pourront consulter leurs paiements
- les clients pourront changer de mode de facturation
- les clients pourront changer d'offre tarifaire
- les administrateurs pourront clôturer des contrats
- les administrateurs pourront faire des relances
- les administrateurs pourront faire du suivi

Un simulateur de compteur Linky est intégré afin de générer automatiquement des consommations d’électricité qui augmentent au fil des mois, et ce pour un utilisateur unique "test".
A l'avenir, il faudrait permettre de pouvoir générer des relevés avec d'autres utilisateurs que "test".



2. STRUCTURE GÉNÉRALE DU PROJET
-------------------------------------------------
Nous avons respecté une architecture MVC : Model View Controller. Cette architecture est clairement visible dans l'arborescence du projet.
Vous trouverez le schéma UML de ce projet pour une vue plus détaillée dans le dossier uml.
La javadoc du projet est accessible dans le dossier javadoc.

- Classes représentant les utilisateurs :
  - Client
  - Administrateur

- Classes liées à la consommation des clients :
  - Releve
  - Facture
  - Contrat

- Gestion des données :
  - Persistance (lecture / écriture des données)
  - Utilisation de HashMap pour stocker les informations

- Simulation :
  - SimulateurLinky (génération des consommations mensuelles)




3. FONCTIONNALITÉS PRINCIPALES
------------------------------------------

A l'aide d'un menu interactif disponible dans la console, les utilisateurs pourront bénéficier des fonctionnalités suivantes :

Côté client :
- Inscription
- Connexion
- Consultation de leur consommation
- Consultation des factures associées à la consommation

Côté administrateur :
- Ajout de nouveaux utilisateurs (clients ou administrateurs)
- Modification des informations des clients

De plus :
- Un SimulateurLinky permet de générer des relevés de consommation qui est incrémentée automatiquement chaque mois
- Les relevés de ces consommations sont utilisés pour générer des factures
- Persistance des données : une gestion des données permettant d'enregistrer et de lire les données dans les fichiers relatifs aux utilisateurs ou à la consommation. Ces fichiers sont accessibles dans le dossier db.


4. PRÉREQUIS
-------------------------

Avant d’exécuter le projet, il est nécessaire d’installer Java.

Version recommandée :
- Java JDK 11 minimum conseillée

Le projet utilise notamment :
- java.util (HashMap, ArrayList, List, Comparator, etc.), java.time (LocalDate, DateTimeFormatter), etc...
- la programmation orientée objet (classes, héritage, polymorphisme)


5. INSTALLATION DE JAVA
----------------------------------------

Étapes pour installer Java :

1. Se rendre sur le site : https://www.oracle.com/java/technologies/downloads/

2. Télécharger le JDK correspondant à votre système d’exploitation (Windows, Linux ou macOS).

3. Installer le JDK en suivant les instructions.

4. Vérifier l’installation en ouvrant un terminal et en tapant :
         java -version
Si Java est correctement installé, la version s’affichera.


6. INSTALLATION DU PROJET
---------------------------------------

1. Cloner le projet à partir du GitLab de la forge (git clone https://forge.univ-lyon1.fr/sae_java2/electronvert.git)

2. Ouvrir le projet dans un IDE Java (Ici, ont été utilisés IntelliJ et NetBeans Apache, mais d'autres IDE sont disponibles)

3. Exécuter la classe MainSimulattion du projet présente dans Source > Linky afin de générer les données des fichiers releves_plein.txt et releves_HPHC.txt

4. Exécuter la classe Main du projet présente dans Source

Vous verrez alors apparaitre le menu interactif dans la console.




7. UTILISATION VIA LA CONSOLE
----------------------------------

- Lancer l’application (Run/Exécuter dans votre IDE, voir section précédente)
- Créer un compte client ou se connecter
- Après connexion, consulter les consommations et/ou les factures (seul l'utilisateur 'test' avec le mot de passe 'test' peut actuellement consulter ses factures relevés) : elles apparaissent au dessus du menu
- Se connecter en tant qu’administrateur pour gérer les utilisateurs (ajout d'utilisateur, modification utilisateur)

