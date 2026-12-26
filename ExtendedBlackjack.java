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

public class ExtendedBlackjack {

    public static Scanner input = new Scanner(System.in).useLocale(Locale.US);
    public static PrintStream output = System.out;
    public static Random random = new Random();
//#################################################################################################################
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
        int nombrePacketCarte = 0;
        do {
            output.print("Donner le nombre de paquets de 52 cartes utilisés (entre 1 et 8) : ");
            nombrePacketCarte = input.nextInt();
            if (nombrePacketCarte < 1 || nombrePacketCarte > 8) {
                output.println("Réponse incorrecte !");
            }
        } while (nombrePacketCarte < 1 || nombrePacketCarte > 8);
        return nombrePacketCarte;
    }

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
            int j = random.nextInt(i) + 1;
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
        if (deck[0] == 0) {
            output.println("Le sabot est vide !");
            return -1;
        }
        int carte = deck[cartesuivante];
        cartesuivante++;
        deck[0]--;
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
                if(miseJoueurs[i] < 1.0 || miseJoueurs[i] > 1000000.0) {
                    output.println("Réponse incorrecte");
                }
            } while(miseJoueurs[i] < 1.0 || miseJoueurs[i] > 1000000.0);
        }
        return miseJoueurs;
    }

//#################################################################################################################
    
    public static void collectBets(boolean[] active, double[] money, double[] bet) {
        output.println("Choix des mises");
        output.println("Pour arrêter de jouer, choisir la mise 0, cet arrêt sera définitif.");
        output.println("Sinon, choisir une mise strictement positive.\n");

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
        for (int i = 0; i < active.length; i++) {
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
        for(int i = 1; i < pHand.length; i++){
            if(pHand[i] == 1){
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
    
    public static boolean chooseDoubleBet(int i, double[] money, double[] bet, int[] pHand) {
        if (money[i] < bet[i]) {
            output.println("Tu n'as plus assez d'argent pour doubler ta mise.");
            return false;
        }
        
        String r;
        output.print("Veux-tu doubler ta mise (et tirer une unique carte) [oui/non] ? ");
        r = input.next();
        
        if (r.equals("oui")) {
            money[i] = money[i] - bet[i];
            bet[i] = bet[i] * 2;
            displayPlayerGameState(money[i], bet[i], pHand, false);
            return true;
        }
        return false;
    }

//#################################################################################################################
    
    public static boolean chooseInsurance(int i, double[] money, double pBet, int[] pHand) {
        double insuranceCost = pBet * 0.25;
        
        if (money[i] < insuranceCost) {
            return false;
        }
        
        String rep;
        output.print("Veux-tu t'assurer pour le quart de ta mise, soit " + insuranceCost + " € contre un Black Jack du croupier [oui/non] ? ");
        rep = input.next();
        
        if (rep.equals("oui")) {
            money[i] = money[i] - insuranceCost;
            displayPlayerGameState(money[i], pBet, pHand, true);
            return true;
        }
        return false;
    }

//#################################################################################################################
    
    public static boolean chooseSurrender(double pBet) {
        String rep;
        output.print("Veux-tu abandonner ce tour et récupérer la moitié de ta mise, soit " + (pBet / 2) + " € [oui/non] ? ");
        rep = input.next();
        
        if (rep.equals("oui")) {
            return true;
        }
        return false;
    }

//#################################################################################################################
    
    public static void displayPlayerGameState(double pMoney, double pBet, int[] pHand, boolean pInsurance) {
        output.print("solde = " + pMoney + " € / mise = " + pBet + " €");
        
        if (pInsurance) {
            output.print(" / assurance = " + (pBet * 0.25) + " €");
        }
        
        output.print(" / cartes : ");
        
        int nbCartes = 0;
        for (int j = 1; j < pHand.length && pHand[j] != 0; j++) nbCartes++;
        
        for (int j = 1; j <= nbCartes; j++) {
            if (j > 1) {
                if (j == nbCartes) output.print(" et ");
                else output.print(", ");
            }
            output.print(cardName(pHand[j]));
        }
        output.println();
    }

//#################################################################################################################
    
    public static void displayNewCardAndPoints(int newCard, int minScore, int bestScore, boolean isPlayer, boolean doubleBet) {
        if (!isPlayer) return;
        
        String determiner = switch(cardName(newCard)) {
            case "dame" -> "une";
            default -> "un";
        };
        
        if (doubleBet) {
            output.println("Tu as tiré " + determiner + " " + cardName(newCard) + ". Tu as " + bestScore + " points.");
        } else {
            if (minScore != bestScore && bestScore <= 21) {
                output.println("Tu as tiré " + determiner + " " + cardName(newCard) + ". Tu as " + minScore + " ou " + bestScore + " points.");
            } else {
                output.println("Tu as tiré " + determiner + " " + cardName(newCard) + ". Tu as " + minScore + " points.");
            }
        }
    }

//#################################################################################################################
    
    public static int playDrawingPhase(int[] hand, int minScore, boolean hasAnAce, int bestScore, boolean isPlayer, int[] deck, boolean doubleBet) {
        boolean endTurn = false;
        boolean space = false;
        int card;
        int finalScore = bestScore;
        String wantCard;
        String pronoun;
        String determiner;
        
        if (bestScore == 21 && cardsNumber(hand) == 2)
            return 22;

        // Si double bet, on tire UNE SEULE carte et on termine
        if (doubleBet) {
            card = drawCard(deck, hand);

            determiner = switch(cardName(card)) {
                case "dame" -> "une";
                default -> "un";
            };

            output.printf("Tu as tiré %s %s.", determiner, cardName(card));

            if (card == 1 && !hasAnAce) {
                hasAnAce = true;
                bestScore += 10;
            }
            else if (card > 10)
                card = 10;

            if (bestScore + card < 22)
                finalScore = bestScore + card;
            else if (minScore + card < 22) {
                finalScore = minScore + card;
            }
            else {
                output.printf(" Tu as %d points.\n", minScore + card);
                output.println("Tu as dépassé 21 points !");
                return -1;
            }

            bestScore += card;
            minScore += card;
            output.printf(" Tu as %d points.\n", finalScore);
            return finalScore;
        }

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
                } else {
                    output.printf("Le croupier a tiré %s %s. ", determiner, cardName(card));
                }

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
                else if (isPlayer) {
                    output.printf(" Tu as %d points.\n", minScore + card);
                    output.println("Tu as dépassé 21 points !");
                    return -1;
                }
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

//#################################################################################################################
    
    public static int playerPlayTurn(int i, double[] money, double[] bet, int[] pHand, int[] deck, boolean[] insurance, boolean dealerHasAnAce) {
        output.println("");
        output.println("--> Tour du joueur " + (i + 1));
        displayPlayerGameState(money[i], bet[i], pHand, false);
        
        int minScore = minScore(pHand);
        int bestScore = bestScore(pHand);
        boolean hasAnAce = hasAnAce(pHand);
        
        if (bestScore == 21) {
            output.println("Black Jack !");
            return 22;
        }
        
        output.println("Tu as " + (hasAnAce && bestScore <= 21 ? minScore + " ou " + bestScore : minScore) + " points.");
        
        boolean doubleBet = chooseDoubleBet(i, money, bet, pHand);
        
        if (!doubleBet && dealerHasAnAce) {
            insurance[i] = chooseInsurance(i, money, bet[i], pHand);
        }
        
        if (!doubleBet) {
            if (chooseSurrender(bet[i])) {
                return 0;
            }
        }
        
        return playDrawingPhase(pHand, minScore, hasAnAce, bestScore, true, deck, doubleBet);
    }

//#################################################################################################################
    
    public static int dealerPlayTurn(int[] dealerMain, int[] deck) {
        output.println("");
        output.println("--> Tour du croupier");
        output.println("Le croupier a les cartes " + cardName(dealerMain[1]) + " et " + cardName(dealerMain[2]) + ".");
        
        int minScore = minScore(dealerMain);
        int bestScore = bestScore(dealerMain);
        boolean hasAnAce = hasAnAce(dealerMain);

        if (bestScore == 21) {
            output.println("Black Jack !");
            return 22;
        }
        
        return playDrawingPhase(dealerMain, minScore, hasAnAce, bestScore, false, deck, false);
    }

//#################################################################################################################
    
    public static int playTurn(boolean[] playerIsActive, double[] money, double[] bet, int[][] playerHand, int[] dealerHand, int[] playerScore, int[] deck, boolean[] insurance) {
        output.println("");
        output.println("Faites vos jeux !");
        
        boolean dealerHasAnAce = (dealerHand[1] == 1);
        
        for(int i = 0; i < playerIsActive.length; i++) {
            if(playerIsActive[i]) {
                playerScore[i] = playerPlayTurn(i, money, bet, playerHand[i], deck, insurance, dealerHasAnAce);
            }
        }
        
        return dealerPlayTurn(dealerHand, deck);
    }

//#################################################################################################################
    
    public static double playerNewMoney(double pMoney, double pBet, int pScore, int dealerScore, boolean pInsurance) {
        double insuranceCost = pBet * 0.25;
        
        if (pScore == 0) {
            return pMoney + (pBet / 2);
        }
        
        if (pScore == 22) {
            if (dealerScore == 22) {
                return pMoney + pBet;
            } else {
                return pMoney + 3 * pBet;
            }
        } else if (pScore == -1) {
            if (pInsurance && dealerScore == 22) {
                return pMoney + 2 * insuranceCost;
            }
            return pMoney;
        } else {
            if (dealerScore == 22) {
                if (pInsurance) {
                    return pMoney + 2 * insuranceCost;
                }
                return pMoney;
            } else if (dealerScore == 0) {
                return pMoney + 2.5 * pBet;
            } else {
                if (dealerScore == pScore) {
                    return pMoney + pBet;
                } else if (pScore > dealerScore) {
                    return pMoney + 2.5 * pBet;
                } else {
                    return pMoney;
                }
            }
        }
    }

//#################################################################################################################
    
    public static void displayPlayerResult(int i, double pMoney, double pBet, int[] pHand, int pScore, int dealerScore, double pNewMoney, boolean pInsurance) {
        output.println("");
        output.println("Résultat du joueur " + (i+1));
        output.print("solde = " + pMoney + " € / mise = " + pBet + " €");
        
        if (pInsurance) {
            output.print(" / assurance = " + (pBet * 0.25) + " €");
        }
        
        output.print(" / cartes : ");
        
        int nbCartes = 0;
        for (int j = 1; j < pHand.length && pHand[j] != 0; j++) nbCartes++;
        
        for (int j = 1; j <= nbCartes; j++) {
            if (j > 1) {
                if (j == nbCartes) output.print(" et ");
                else output.print(", ");
            }
            output.print(cardName(pHand[j]));
        }
        output.println();
        
        if (pScore == 0) {
            output.println("Tu as abandonné pour cette partie, tu récupères la moitié de ta mise, soit " + (pBet / 2) + " €");
        } else if (pScore == -1) {
            output.println("Tu as dépassé 21 points !");
        } else if (pScore == 22) {
            output.println("Black Jack !");
        } else {
            output.println("Tu as " + pScore + " points.");
        }
        
        if (pScore != 0) {
            if (pScore == dealerScore) {
                output.println("Tu es à égalité avec le croupier, tu récupères ta mise, soit " + pBet + " €");
            } else if (pNewMoney > pMoney + pBet) {
                output.println("Tu gagnes contre le croupier, tu récupères 2.5 fois ta mise, soit " + (2.5 * pBet) + " €");
            } else if (pNewMoney == pMoney) {
                output.println("Tu perds contre le croupier, tu ne récupères rien.");
            }
            
            if (pInsurance) {
                output.println("Tu perds contre le croupier, tu ne récupères rien.");
                output.println("Tu t'es assuré contre un Black Jack du croupier.");
                if (dealerScore == 22) {
                    output.println("Le croupier a fait un Black Jack, tu récupères 2 fois ta prime d'assurance, soit " + (2 * pBet * 0.25) + " €");
                } else {
                    output.println("Le croupier n'a pas fait de Black Jack, tu ne récupères rien.");
                }
            }
        }
        
        output.println("Ton solde est de " + pNewMoney + " €");
    }
//#################################################################################################################
    
    public static void processAndDisplayResults(boolean[] playerIsActive, double[] money, double[] bet, int[][] playerHand, int[] playerScore, int dealerScore, boolean[] insurance) {
        output.println("");
        output.println("--> Résultats de la partie <--");
        output.println("");
        output.println("Le croupier a " + dealerScore + " points.");
        
        for (int i = 0; i < playerIsActive.length; i++) {
            if (!playerIsActive[i]) continue;
            
            double newMoney = playerNewMoney(money[i], bet[i], playerScore[i], dealerScore, insurance[i]);
            displayPlayerResult(i, money[i], bet[i], playerHand[i], playerScore[i], dealerScore, newMoney, insurance[i]);
            money[i] = newMoney;
        }
    }

//#################################################################################################################
    
    public static boolean playRound(boolean[] active, double[] money, int[] deck) {
        double[] bet = new double[active.length];
        int[][] playerHand = new int[active.length][10];
        int[] dealerHand = new int[10];
        int[] playerScore = new int[active.length];
        boolean[] insurance = new boolean[active.length];

        output.println("");
        collectBets(active, money, bet);

        boolean stillActive = false;
        for (boolean a : active) if (a) stillActive = true;
        if (!stillActive) return false;

        shuffleCards(deck);
        dealInitialCards(active, playerHand, dealerHand, deck);

        output.println("");
        for (int i = 0; i < active.length; i++) {
            if (!active[i]) continue;
            output.println("Joueur " + (i + 1) + " : solde = " + money[i] + " € / mise = " + bet[i] + " € / cartes : " + cardName(playerHand[i][1]) + " et " + cardName(playerHand[i][2]));
        }

        output.println("");
        output.println("Le croupier a les cartes " + cardName(dealerHand[1]) + " et ? .");

        int dealerScore = playTurn(active, money, bet, playerHand, dealerHand, playerScore, deck, insurance);

        processAndDisplayResults(active, money, bet, playerHand, playerScore, dealerScore, insurance);

        for (boolean a : active) if (a) return true;
        return false;
    }

//#################################################################################################################
    
    public static double[][] playGame(int nbJoueurs, int nbPaquets) {
        double[] money = miseDeDepartJoueurs(nbJoueurs);
        boolean[] active = new boolean[nbJoueurs];
        for (int i = 0; i < nbJoueurs; i++) active[i] = true;
        double[] initialMoney = money.clone();

        int[] deck = generateCards(nbPaquets);

        int partieCount = 1;
        while (true) {
            output.println("");
            if (partieCount == 1) {
                output.println("     PREMIÈRE PARTIE");
            } else {
                output.println("     NOUVELLE PARTIE ?");
            }

            boolean anyActive = playRound(active, money, deck);
            if (!anyActive) break;

            partieCount++;
        }

        output.println("");
        output.println("Et le combat cessa faute de combattants.");
        output.println("");

        for (int i = 0; i < nbJoueurs; i++) {
            double gain = money[i] - initialMoney[i];
            if (gain >= 0) {
                output.println("Joueur " + (i + 1) + ": tu as gagné " + gain + " €.");
            } else {
                output.println("Joueur " + (i + 1) + ": tu as perdu " + (-gain) + " €.");
            }
        }

        double[][] result = new double[2][nbJoueurs];
        for (int i = 0; i < nbJoueurs; i++) {
            result[0][i] = initialMoney[i];
            result[1][i] = money[i];
        }

        return result;
    }

//#################################################################################################################
    
    public static void main(String[] args) {
        int nbJoueurs = nbJoueur();
        int nbPaquets = nbPackets();
        playGame(nbJoueurs, nbPaquets);
        //ExtendedBlackjack.displayPlayerResult(1, 150.75, 32, new int[]{3, 1, 2, 4}, 17, 22, 166.75, true);
    }
}

