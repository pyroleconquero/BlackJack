# Blackjack en Java
 
Un Blackjack jouable dans la console, de 1 à 6 joueurs, développé **deux fois** : d'abord en programmation procédurale, puis en **programmation orientée objet**.
 
Projet de BUT Informatique (IUT de Montpellier-Sète), réalisé en binôme par **Alexandre Sabater** et **Yanis Charlopin** (50 % / 50 %).
 
## Le principe
Chaque joueur affronte le croupier. Le but est d'avoir un total plus proche de **21** que lui, sans le dépasser.
 
| Carte | Valeur |
|---|---|
| 2 à 10 | Sa valeur |
| Valet, Dame, Roi | 10 |
| As | 1 ou 11 |
 
Un **Blackjack** est un total de 21 avec les deux premières cartes.
 
## Les actions
- **Miser** (une mise de 0 fait quitter la table)
- **Tirer** une carte ou s'arrêter
- **Doubler** sa mise, pour recevoir une seule carte de plus
- **S'assurer** contre le Blackjack du croupier (quand il montre un as)
- **Abandonner** et récupérer la moitié de sa mise
 
Avec une mise de 1 €, un joueur récupère 3 € s'il gagne avec un Blackjack, 2,50 € pour une victoire simple et 1 € en cas d'égalité (règles du projet).
 
## Deux versions
 
| | Version procédurale | Version orientée objet |
|---|---|---|
| Dossier | `version-procedurale/` | `version-objet/` |
| Organisation | Méthodes statiques et tableaux | Classes avec chacune leur rôle |
| Joueurs | Humains | Humains ou ordinateur |
| Bonus | Version de base et version étendue | Simulation de stratégie |
 
La version de base (`Blackjack.java`) permet de miser et de tirer. La version étendue (`ExtendedBlackjack.java`) ajoute le doublement, l'assurance et l'abandon.
 
### Les classes de la version objet
| Classe | Rôle |
|---|---|
| `BlackjackMain` | Menu et lancement |
| `BlackjackGame` | Déroulement des manches |
| `Player` / `Dealer` | Joueur et croupier |
| `Card` / `CardSequence` | Carte et suite de cartes |
| `Hand` / `Shoe` | Main et sabot |
| `UserInterface` | Saisies et affichages |
| `IA` | Stratégie de l'ordinateur |
 
## Le joueur ordinateur
Il estime par simulation les scores probables du croupier, puis compare le gain espéré selon qu'il tire ou s'arrête. Un mode du menu teste cette stratégie jusqu'à la ruine, au doublement du solde ou à la limite de manches.
 
## Installation et lancement
Il faut un JDK 17 ou plus récent.
 
```bash
git clone https://github.com/pyroleconquero/blackjack-java.git
cd blackjack-java
```
 
**Version orientée objet**
```bash
cd version-objet
javac -encoding UTF-8 *.java
java BlackjackMain
```
 
**Version procédurale** (depuis la racine du projet)
```bash
cd version-procedurale
javac -encoding UTF-8 *.java
java ExtendedBlackjack
```
 
Pour la version de base : `java Blackjack`.
 
