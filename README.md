# Projet selenium sur l'application E-booking
## Introduction
Ce projet est realisé par avec l'outil d'automatisation de test ***Selenium*** et le framework ***TestNG***. Il est développé avec ***Java 25*** et géré par la gestionnaire ***Maven***. 

## Couverture de test
Le projet couvre 7 scénarios dans l'application E-booking dont les 3 majeurs sont :
- Le parcours de l'authentification réussie
- Le parcours d'inscription réussie
- Le parcours de prise de rendez-vous réussie avec un prestataire en fonction de ses disponibilités

Le rapport des tests est dans le fichier [index.html](./rendu/index.html).

## Les préconditions
Pour lancer le test, il faut vérifier au préalable les pré-conditions :
- L'application E-booking est lancée (back/front et le service de base de données)
- Les inscriptions sont validées à condition que l'email n'existe pas encore dans la base
- L'authentification passe seulement si les informations correspondent à un utilisateur valide

## Lancer l'application 
On lance l'application :
- soit directement sur un IDE (Intellij, Eclipse, /...) 
en lançant le fichier [FullRegressionTest.xml](./src/test/resources/testsuite/FullRegressionTest.xml). 
- soit en exécutant la commande Maven : 
```
mvn clean test
```