//Je souhaite vous informer que mon binôme et moi 
//avons fourni un travail égal sur ce projet. Cependant, 
//en raison de problèmes techniques avec GitLab, Alexandre n’a pas pu “push” 
//son travail directement sur le dépôt. Il me transmettait donc ses parties afin 
//que je puisse les intégrer et les pousser moi-même.
//Nous tenions simplement à préciser que cette organisation était 
//due à un souci technique et non à un déséquilibre dans la répartition du travail.
//Mais celui-ci a finalement réussi a régler le probleme ce qui lui a permis de pousser les dernieres fonctions
//

import java.util.Random;
import java.util.Scanner;
import java.util.Locale;
import java.io.PrintStream;

public class Blackjack {

    public static Scanner input = new Scanner(System.in).useLocale(Locale.US);
    public static PrintStream output = System.out;
    public static Random random = new Random();
//#################################################################################################################
    // Sert à limiter le nombre de joueurs de 1 à 6
    public static int nbJoueur() {
        int nombre_joueur = 0;
        do {
            output.print("Donner le nombre de joueurs (entre 1 et 6) : ");
            nombre_joueur = input.nextInt();
            if (nombre_joueur < 1 || nombre_joueur > 6) {
                output.println("Réponse incorrecte !");
            }
        } while (nombre_joueur < 1 || nombre_joueur > 6);
        return nombre_joueur;
    }
//#################################################################################################################
    
    public static int nbPackets() {
        Scanner input = new Scanner(System.in);
        int nombrePacketCarte = 0;
        do {
            System.out.print("Donner le nombre de paquets de 52 cartes utilisés (entre 1 et 8) : ");
            nombrePacketCarte = input.nextInt();
            if (nombrePacketCarte < 1 || nombrePacketCarte > 8) {
                System.out.println("Réponse incorrecte !");
            }
        } while (nombrePacketCarte < 1 || nombrePacketCarte > 8);
        return nombrePacketCarte;
    }

    // Génère un sabot de n paquets
    public static int[] generateCards(int n) {
       
        int[] unPacketCarte = new int[52];
        for (int i = 0; i < 52; i++) { 
            unPacketCarte[i] = (i % 13) + 1; 
        }

        int[] cartes = new int[n * 52 + 1];
        cartes[0] = n * 52; 

        for (int i = 1; i <= n * 52; i++) {
            cartes[i] = unPacketCarte[(i - 1) % 52];
        }

        return cartes;
    }

//#################################################################################################################
    
    public static void shuffleCards(int[] deck) {
        for (int i = deck.length - 1; i > 1; i--) {
            int j = random.nextInt(i)+1;
            int temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }
    }



//#################################################################################################################
    
    public static int cardsNumber(int[] tab){
        return tab[0];
    
    }

//#################################################################################################################
    
    public static int cartesuivante = 1;

    public static int drawCard(int[] deck, int[] hand) {
        if (deck[0]==0) {
            output.println("Le sabot est vide !");
            return -1;
        }
        int carte = deck[cartesuivante];
        cartesuivante++;
        deck[0] --;
        hand[0]++;
        for (int i = 1; i < hand.length; i++) {
            if (hand[i] == 0) {
                hand[i] = carte;
                break;
            }
        }

        return carte;
    }

//#################################################################################################################
    
    public static double[] miseDeDepartJoueurs(int nombreJoueur) {
        double[] miseJoueurs = new double[nombreJoueur];

        for (int i = 0; i < nombreJoueur; i++) {
            do {
                output.print("Donner la somme en Euros que possède le joueur " + (i + 1) + " (entre 1.0 et 1000000.0) : ");
                miseJoueurs[i] = input.nextDouble();
                if(miseJoueurs[i]<1.0 || miseJoueurs[i]>1000000.0) {
                    output.println("Réponse incorrecte");
                }
            }while(miseJoueurs[i]<1.0 || miseJoueurs[i]>1000000.0);
        }
        return miseJoueurs;
    }

//#################################################################################################################
    
    public static void collectBets(boolean[] active, double[] money, double[] bet) {
        output.println("Choix des mises");
        output.println("Pour arrêter de jouer, choisir la mise 0, cet arrêt sera définitif.\n" +
                     "Sinon, choisir une mise strictement positive.\n");

        for (int i = 0; i < money.length; i++) {
            output.print("Joueur " + (i + 1) + ", donne ta mise en Euros (entre 0.0 et " + money[i] + ") : ");
            bet[i] = input.nextDouble();

            while (bet[i] < 0 || bet[i] > money[i]) {
                output.print("Réponse incorrecte ! Recommence : ");
                bet[i] = input.nextDouble();
            }

            if (bet[i] == 0) {
                active[i] = false;
            }

            money[i] = money[i] - bet[i];
        }
    }

//#################################################################################################################
    
    public static boolean playersRemain(boolean[] active) {
        for (int i = 0; i<active.length; i++) {
            if(active[i]) return true;
        }
        return false;
    }
//#################################################################################################################
    
    public static String cardName(int carte) {
        return switch (carte) {
            case 1  -> "as";
            case 2  -> "2";
            case 3  -> "3";
            case 4  -> "4";
            case 5  -> "5";
            case 6  -> "6";
            case 7  -> "7";
            case 8  -> "8";
            case 9  -> "9";
            case 10 -> "10";
            case 11 -> "valet";
            case 12 -> "dame";
            case 13 -> "roi";
            default -> "Carte inconnue";
        };
    }

//#################################################################################################################
    
    public static int minScore(int[] hand) {
        int total = 0;

        for(int i = 1; i < hand.length; i++){
            if(hand[i] > 10){
                total += 10;
            }
            else{
                total += hand[i];
            }
        }
        return total;
    }

//#################################################################################################################
   
    public static int bestScore(int[] hand) {
        int total = 0;
        boolean hasAnAce = false;
        
        for(int i = 1; i < hand.length; i++){
            if(hand[i] > 10){
                total += 10;
            }
            else if(!hasAnAce && hand[i] == 1){
                total += 11;
                hasAnAce = true;
            }
            else{
                total += hand[i];
            }
        }
        return total;
    }

//#################################################################################################################
    
    public static boolean hasAnAce(int[] pHand){
        for(int i = 1; i<pHand.length; i++){
            if(pHand[i]==1){
                return true;
            }
        }
        return false;
    }

//#################################################################################################################
    
    public static void dealInitialCards(boolean[] playerIsActive, int[][] playerHand, int[] dealerHand, int[] deck) {
        for (int i = 0; i < playerIsActive.length; i++) {
            if (playerIsActive[i]) {
                drawCard(deck, playerHand[i]);
            }
        }

        drawCard(deck, dealerHand);

        for (int i = 0; i < playerIsActive.length; i++) {
            if (playerIsActive[i]) {
                drawCard(deck, playerHand[i]);
            }
        }   

        drawCard(deck, dealerHand);
    }

//#################################################################################################################
    
    public static double[] miseDesJoueurs(double[] tabMise, int[] packetcarte) {
        double[] miseJoueurs = new double[tabMise.length];
        boolean[] joueurActif = new boolean[tabMise.length];
        int[] nbcartesJoueurs = new int[3];

        for (int i = 0; i < joueurActif.length; i++) {
            joueurActif[i] = true;
        }

        shuffleCards(packetcarte);
        collectBets(joueurActif, tabMise, miseJoueurs);

        if (!playersRemain(joueurActif)) {
            output.println("Et le combat cessa faute de combattants.");
            return miseJoueurs;
        } 
        else {
            for (int i = 0; i < joueurActif.length; i++) {
                if (joueurActif[i]) {
                    int carte1 = drawCard(packetcarte, nbcartesJoueurs);
                    int carte2 = drawCard(packetcarte, nbcartesJoueurs);
                    int[] pHand = {carte1, carte2};
                    int valeurMin = minScore(pHand);
                    int valeurBest = bestScore(pHand);

                    if(valeurMin != valeurBest){
                        output.println("Joueur " + (i + 1) + " : solde = " + tabMise[i] + " € / mise = " + miseJoueurs[i] + 
                                   " € / cartes : " + cardName(carte1) + " et " + cardName(carte2) +
                                   "\nTu as "+ valeurMin +" ou " + valeurBest +" points");
                    }
                    else{
                        output.println("Joueur " + (i + 1) + " : solde = " + tabMise[i] + " € / mise = " + miseJoueurs[i] + 
                                   " € / cartes : " + cardName(carte1) + " et " + cardName(carte2) +
                                   "\nTu as "+ valeurMin +" points");

                    }
                }
            }

            int carteCroupier = drawCard(packetcarte, nbcartesJoueurs);
            output.println("Le croupier a les cartes " + cardName(carteCroupier) + " et ?");
            return miseJoueurs;
        }
    }

//################################################################################################################

    public static boolean playRound(boolean[] active, double[] money, int[] deck) {

        double[] bet = new double[active.length];
        int[][] playerHand = new int[active.length][10];
        int[] dealerHand = new int[10];
        int[] playerScore = new int[active.length];

        // 1) Annonce et paiement des mises
        output.println("Choix des mises \n");
        output.println("Pour arrêter de jouer, choisir la mise 0, cet arrêt sera définitif.");
        output.println("Sinon, choisir une mise strictement positive.\n");

        collectBets(active, money, bet);

        boolean stillActive = false;
        for (boolean a : active) if (a) stillActive = true;
        if (!stillActive) return false;

        // 2) Mélange + distribution
        shuffleCards(deck);
        dealInitialCards(active, playerHand, dealerHand, deck);

        // Affichage joueurs
        for (int i = 0; i < active.length; i++) {
            if (!active[i]) continue;

            output.println("Joueur " + (i+1) + " : solde = " 
                + money[i] + " € / mise = " + bet[i] 
                + " € / cartes : " + cardName(playerHand[i][1]) 
                + " et " + cardName(playerHand[i][2]) + "\n");
        }

        // Affichage croupier
        output.println("Le croupier a les cartes " + cardName(dealerHand[1]) + " et ? .\n");


        // 3) Tirages des cartes
        int dealerScore = playTurn(active, money, bet, playerHand, dealerHand, playerScore, deck);

        // 4) Résultats
        output.println("\n--> Résultats de la partie <--\n");
        output.println("Le croupier a " + dealerScore + " points.\n");

        for (int i = 0; i < active.length; i++) {
            if (!active[i]) continue;

            output.println("Résultat du joueur " + (i+1));
            output.print("solde = " + money[i] + " € / mise = " + bet[i] + " € / cartes : ");

            int nbCartes = 0;
            for (int j = 0; j < playerHand[i].length && playerHand[i][j] != 0; j++) nbCartes++;

            // Affichage avec "et" avant la dernière carte
            for (int j = 1; j < nbCartes; j++) {
                if (j > 1) {
                    if (j == nbCartes - 1) output.print(" et ");
                    else output.print(", ");
                }
                output.print(cardName(playerHand[i][j]));
            }
            output.print("\n");


            int sc = playerScore[i];
            if (sc == -1) {
                output.println("Tu as dépassé 21 points !");
            } 
            else if (sc == 22) {
                output.println("Tu as 21 points.");
            } 
            else {
                output.println("Tu as " + sc + " points.");
            }

            double oldMoney = money[i];
            money[i] = playerNewMoney(oldMoney, bet[i], sc, dealerScore);

            if (sc == dealerScore) {
                output.println("Tu es à égalité avec le croupier, tu récupères ta mise, soit " + bet[i] + " €");
            } 
            else if (money[i] == oldMoney) {
                output.println("Tu perds contre le croupier, tu ne récupères rien.");
            }

            output.println("Ton solde est de " + money[i] + " €");

        }

        // retourne true si au moins 1 joueur reste actif
        for (boolean a : active) if (a) return true;
        return false;
    }


//#########################################################################
    public static double[][] playGame(int nbJoueurs, int nbPaquets) {
        // 1) Initialisation des soldes
        double[] money = miseDeDepartJoueurs(nbJoueurs); // utilise ton code existant
        boolean[] active = new boolean[nbJoueurs];
        for (int i = 0; i < nbJoueurs; i++) active[i] = true;
    
        double[] initialMoney = money.clone();

        // 2) Initialisation du sabot
        int[] deck = generateCards(nbPaquets);

        // 3) Boucle des parties
        int partieCount = 1;
        while (true) {
            output.println("\n    PARTIE " + partieCount + "\n");

            // appelle playRound qui gère une partie complète
            boolean anyActive = playRound(active, money, deck);
            if (!anyActive) break;

            partieCount++;
            output.println("\n    NOUVELLE PARTIE ?\n");
        }

        // 4) Message final
        output.println("Et le combat cessa faute de combattants.");

        // 5) Matrice résultat
        double[][] result = new double[2][nbJoueurs];
        for (int i = 0; i < nbJoueurs; i++) {
            result[0][i] = initialMoney[i]; // solde initial
            result[1][i] = money[i];        // solde final
        }

        return result;

    }


//#########################################################################
    public static double playerNewMoney(double pMoney, double pBet, int pScore, int dealerScore) {
        if(pScore==22) {
            if(dealerScore==22) {
                return pMoney+pBet;
            }
            else if(dealerScore==0) {
                return pMoney+3*pBet;
            }
            else {
                return pMoney+3*pBet;
            }
        }
        else if(pScore==-1) {
            if(dealerScore==22) {
                return pMoney;
            }
            else if(dealerScore==0) {
                return pMoney;
            }
            else {
                return pMoney;
            }
        }
        else {
            if(dealerScore==22) {
                return pMoney;
            }
            else if(dealerScore==0) {
                return pMoney+2.5*pBet;
            }
            else {
                if(dealerScore==pScore) {
                    return pMoney+pBet;
                }
                else if(pScore>dealerScore) {
                    return pMoney+2.5*pBet;
                }
                else {
                    return pMoney;
                }
            }
        }
    }
   
//#########################################################################
    public static void displayGameInit(boolean[] playerIsActive, double[] playerMoney, double[] playerBet, int[][] playerHand, int dealerVisibleCard){
        double[] miseJoueurs = new double[playerMoney.length];
        int[] dealerHand = new int[3];

        if (!playersRemain(playerIsActive)) {
            output.println("Et le combat cessa faute de combattants.");
        } 
        else {
            for (int i = 0; i < playerHand.length; i++) {
                if (playerIsActive[i]) {
                    output.println("Joueur " + (i + 1) + " : solde = " + playerMoney[i] + " € / mise = " + playerBet[i] + 
                                   " € / cartes : " + cardName(playerHand[i][1]) + " et " + cardName(playerHand[i][2]));
                }
            }

            output.println("Le croupier a les cartes " + dealerVisibleCard + " et ? .");
        }
    }
//#########################################################################
    
    public static int playDrawingPhase(int[] hand, int minScore, boolean hasAnAce, int bestScore, boolean isPlayer, int[] deck) {
        boolean endTurn = false;
        boolean space = false;
        int card;
        int finalScore = bestScore;
        String wantCard;
        String pronoun;
        String determiner;
        
        if (bestScore == 21 && cardsNumber(hand) == 2)
            return 22;

        if (isPlayer)
            pronoun = "Tu as";
        else
            pronoun = "Il a";

        while (endTurn == false) {
            wantCard = "undefined";

            if (space == true && isPlayer)
                output.printf(" ");

            if (hasAnAce && isPlayer && bestScore < 22)
                output.printf("%s %d ou %d points.\n", pronoun, minScore, bestScore);
            else if (!isPlayer && bestScore < 22)
                output.printf("%s %d points.\n", pronoun, bestScore);
            else
                output.printf("%s %d points.\n", pronoun, minScore);
            while (isPlayer && (!wantCard.equals("oui") && !wantCard.equals("non"))) {
                output.printf("Veux-tu tirer une carte [oui/non] ? ");
                wantCard = input.next();
            }

            if (wantCard.equals("oui") || (!isPlayer && bestScore <= 17)) {
                card = drawCard(deck, hand);

                determiner = switch(cardName(card)) {
                    case "dame" -> "une";
                    default -> "un";
                };

                if (isPlayer) {
                    output.printf("Tu as tiré %s %s.", determiner, cardName(card));
                }
                else
                    output.printf("Le croupier a tiré %s %s. ", determiner, cardName(card));

                if (card == 1 && !hasAnAce) {
                    hasAnAce = true;
                    bestScore += 10;
                }
                else if (card > 10)
                    card = 10;

                if (bestScore + card < 22)
                    finalScore = bestScore + card;
                else if (minScore + card < 22 && isPlayer)
                    finalScore = minScore + card;
                else if (isPlayer)
                    return -1;
                else
                    return 0;

                bestScore += card;
                minScore += card;
            }

            else
                endTurn = true;

            space = true;
        }
        return finalScore;
    }

//#########################################################################
    
    public static void displayPlayerGameState(double pMoney, double pBet, int[] pHand){
        System.out.println("solde = " + pMoney + " € / mise = " + pBet + 
                                   " € / cartes : " + cardName(pHand[1]) + " et " + cardName(pHand[2]));
    }

//#########################################################################
    
    public static void displayNewCardAndPoints(int valeurCard, int minScore, int bestScore, boolean isPlayer){
        if(isPlayer){
            if(valeurCard == 0){
                if(minScore != bestScore && bestScore <= 21){
                    System.out.println("Tu as "+ minScore +" ou " + bestScore +" points");
                }
                else{
                    System.out.println("Tu as "+ minScore +" points");
                }
            
            }
            else{
                String determinant = switch(cardName(valeurCard)){
                    case "dame" -> "une";
                    default ->"un";
                };
                if(minScore != bestScore && bestScore <= 21){
                    System.out.println("Tu as tiré "+ determinant +" "+ cardName(valeurCard)+" . Tu as "+ minScore +" ou " + bestScore +" points");
                }
                else{
                    System.out.println("Tu as tiré "+ determinant +" "+ cardName(valeurCard)+" . Tu as "+ bestScore +" points");
                }
            }
        }
    }
//#########################################################################
    
    public static int playerPlayTurn(int i, double pMoney, double pBet, int[] pHand, int[] deck) {
        output.println("");
        output.println("--> Tour du joueur "+ (i + 1));
        displayPlayerGameState(pMoney, pBet, pHand);
        int minScore = minScore(pHand);
        int bestScore = bestScore(pHand);
        boolean hasAnAce = hasAnAce(pHand);

        if (bestScore == 21) {
            System.out.println("Black Jack !");
            return 22;
        }
        else {
            //displayNewCardAndPoints(0, minScore, bestScore, true);
            return playDrawingPhase(pHand, minScore, hasAnAce, bestScore, true, deck);
        }
    }
//#########################################################################
    
    public static int dealerPlayTurn(int[] dealerMain, int[] deck){
        System.out.println("--> Tour du croupier ");
        System.out.println("Le croupier a les cartes "+ cardName(dealerMain[1])+ " et "+ cardName(dealerMain[2])+".");
        int minScore = minScore(dealerMain);
        int bestScore = bestScore(dealerMain);
        boolean hasAnAce = hasAnAce(dealerMain);

        if (bestScore == 21) {
            System.out.println("Black Jack !");
            return 22;
        }
        else {
            //displayNewCardAndPoints(0, minScore, bestScore, true);
            return playDrawingPhase(dealerMain, minScore, hasAnAce, bestScore, false, deck);
        }

    }

//#########################################################################
    
    public static int playTurn(boolean[] playerIsActive, double[] money, double[] bet, int [][] playerHand, int[] dealerHand, int[] playerScore, int[] deck){
        System.out.println("Faites vos jeux !");
        for(int i = 0; i<playerIsActive.length; i++){
            if(playerIsActive[i])
                playerScore[i] = playerPlayTurn(i, money[i], bet[i],playerHand[i],deck);

        }
        return dealerPlayTurn(dealerHand, deck);
    }


//#########################################################################
    
    public static void main(String[] args) {
        Blackjack.playGame(nbJoueur(), nbPackets());
	    //Blackjack.playerPlayTurn(0, 150, 150, new int[]{2,1,7,0,0}, new int[]{4,8,1,1,8});
    }
}
