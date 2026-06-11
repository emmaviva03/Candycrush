public class Candycrush {
	public static void main (String[] args){
		
		//initialisation des variables
		
		//grille de taille 5x5
		char[][] grille = genererGrille();
		//variable definissant la fin de partie
		boolean fin_partie = false ;
		//tableau pour vider les combot
		boolean[][] aSupprimer = new boolean [5][5];
		Ecran.afficher("Pour gagner, fait un maximum de combot, si il n'y en as pas d'effectuer durant un tour, la partie se termine !") ;
		Ecran.sautDeLigne();
		afficherGrille(grille);
		//Programme principal
		do {
			//echange de deux lettres dans la grille
			permutation(grille);
			afficherGrille(grille);
			Ecran.sautDeLigne();
			Ecran.sautDeLigne();
			//recherche toutes les lettres align�es dans la grille
			combots(grille, aSupprimer);
			//definie si des combots sont existant ; si non = fin de partie
			fin_partie = fin(grille, aSupprimer) ;
			//supprime les combots
			suppression(grille, aSupprimer) ;
			afficherGrille(grille);
			Ecran.sautDeLigne();
			Ecran.sautDeLigne();
			//fait tomber les lettres au dessus du combot vers le bas si c'est vide
			tomberRemplir(grille);
			afficherGrille(grille);
			Ecran.sautDeLigne();
		} while ( fin_partie == false) ;
		Ecran.sautDeLigne();
		Ecran.afficher("Fin de partie, tu n'as pas realiser de combots au dernier tour !");
	}
		
		
		//fonction pour generer un caractere aleatoire
		static char genererCaractere(){
			char[] caractere = {'C','A','N','D','Y'};
			int indiceAleatoire = (int)(Math.random()*5);
			return caractere[indiceAleatoire];
		}
		
		//fonction pour generer
		static char[][] genererGrille(){
			char[][] grille = new char [5][5];
			for (int ligne = 0 ; ligne < 5 ; ligne ++) {
				for (int colonne = 0 ; colonne < 5 ; colonne ++) {
					grille[ligne][colonne] = genererCaractere() ;
				}
			}
		return grille;
		}
		
		//fonction pour afficher la grille
		static void afficherGrille(char[][]grille){
			Ecran.afficher("     1    2    3    4    5 ") ;
			Ecran.sautDeLigne() ;
			Ecran.afficher("   + -  + -  + -  + - + - +") ;
			for (int ligne = 0 ; ligne < 5 ; ligne ++) {
				Ecran.sautDeLigne() ;
				Ecran.afficher(ligne+1) ;
				for (int colonne = 0 ; colonne < 5 ; colonne ++) {
					Ecran.afficher(" | ");
					if (colonne == 5){
						Ecran.afficher(" | ") ;
					}
					Ecran.afficher(grille[ligne][colonne]) ;
				}
				Ecran.afficher(" | ");
				Ecran.afficher(ligne+1) ;
			}
			Ecran.sautDeLigne() ;
			Ecran.afficher("   + -  + -  + -  + - + - +") ;
			Ecran.sautDeLigne() ;
			Ecran.afficher("     1    2    3    4    5 ") ;
		}
		
		//fonction pour permuter deux cases
		static void permutation(char[][]grille) {
			int ligne , colonne ;
			String choix ;
			//Saisie de la ligne de la case
			Ecran.sautDeLigne() ;
			Ecran.afficher("Choisissez une case a�permuter :") ;
			Ecran.sautDeLigne() ;
			Ecran.afficher("Numero de ligne ?") ;
			Ecran.sautDeLigne() ;
			ligne = Clavier.saisirInt() ;
			while ((ligne < 1) || (ligne > 5)){
				Ecran.afficher("Ligne incorrect, veuillez saisir une case valide") ;
				Ecran.sautDeLigne() ;
				ligne = Clavier.saisirInt() ;
				Ecran.sautDeLigne() ;
			}
			//saisie de la colonne de la case
			Ecran.sautDeLigne() ;
			Ecran.afficher("Numero de colonne ?") ;
			Ecran.sautDeLigne() ;
			colonne = Clavier.saisirInt() ;
			while ((colonne < 1) || (colonne > 5)){
				Ecran.afficher("Colonne incorrect, veuillez saisir une case valide") ;
				Ecran.sautDeLigne() ;
				colonne = Clavier.saisirInt() ;
				Ecran.sautDeLigne() ;
			}
			//saisie de la direction de l'echange
			Ecran.sautDeLigne() ;
			Ecran.afficher("Avec quel case l'echanger ? (haut/bas/gauche/droite)") ;
			Ecran.sautDeLigne() ;
			choix = Clavier.saisirString() ;
			Ecran.sautDeLigne() ;
			//Test de la valeur du choix
			while (verifChoix(grille, choix, ligne, colonne) == false){
				Ecran.afficher("Choix incorrect, veuillez saisir une case adjacente valide") ;
				Ecran.sautDeLigne() ;
				choix = Clavier.saisirString() ;
				Ecran.sautDeLigne() ;
			}
			//calcul de la case a echanger
			int ligne_bis = ligne ;
			int colonne_bis = colonne ;
			switch (choix) {
				case "haut" :
					ligne_bis = ligne -1 ;
					break ;
				case "bas" :
					ligne_bis = ligne + 1 ;
					break ;
				case "gauche" :
					colonne_bis = colonne - 1 ;
					break ;
				case "droite" :
					colonne_bis = colonne + 1 ;
					break ;
			}
			//permutation
			char permute = grille[ligne-1][colonne-1] ;
			grille[ligne-1][colonne-1] = grille[ligne_bis-1][colonne_bis-1] ;
			grille[ligne_bis-1][colonne_bis-1] = permute ;
					
					
		}
			
		//fonction qui verifie si le choix d'une case a� permuter est posible selon l'emplacement (ex: en bordure)
		static boolean verifChoix(char[][]grille, String choix, int ligne, int colonne) {
			if (choix.equals("haut")) {
				if ( (ligne - 1) < 1) {
					return false ;
				}
				return true ;
			}
			if (choix.equals("bas")) {
				if ( (ligne + 1) > 5) {
					return false ;
				}
				return true ;
			}
			if (choix.equals("gauche")) {
				if ( (colonne - 1) < 1) {
					return false ;
				}
				return true ;
			}
			if (choix.equals("droite")) {
				if ( (colonne + 1) > 5) {
					return false ;
				}
				return true ;
			}
			return true ;
		}
		
		//fonction cherchant tous les triplets, quadruplets etc sur les lignes et colonnes et les suppriment
		static boolean [][] combots(char[][]grille, boolean [][] aSupprimer) {
			//remet la grille aSupprimer a false
			for (int ligne = 0; ligne < 5; ligne ++) {
				for (int colonne = 0 ; colonne < 5; colonne ++) {
					aSupprimer[ligne][colonne] = false ;
				}
			}
			//compteur par ligne
				for (int ligne = 0; ligne < 5; ligne++) {   
				int compteur = 1;                 
				for (int colonne = 1; colonne < 5; colonne++) {
					if (grille[ligne][colonne] == grille[ligne][colonne - 1] && grille[ligne][colonne] != '-') {
						compteur = compteur + 1 ;
					} else {
						if (compteur>= 3) {
							for (int position = 0; position < compteur; position++) {
								aSupprimer[ligne][colonne - 1 - position] = true;
							}
						}
						//redemarre le compteur si lettre differente de la precedente
						compteur = 1 ;
					}
				}
				//verifier la serie a la fin de la ligne 
				if (compteur >= 3) {
					for(int position = 0; position < compteur; position++)
						aSupprimer[ligne][4 - position] = true;
					}
				}
			//compteur par colonne
			for (int colonne = 0; colonne < 5; colonne++) {
				int compteur = 1 ;
				for (int ligne = 1; ligne < 5; ligne++) {
					if (grille[ligne][colonne] == grille[ligne - 1][colonne] && grille[ligne][colonne] != '-') {
						compteur = compteur + 1 ;
					} else {
						if (compteur >= 3){
							for (int position = 0; position < compteur; position++){
								aSupprimer [ligne - 1 - position][colonne]= true;
							}
						}
						compteur = 1 ;
					}
				}
				// Verifier la serie a� la fin de la colonne
				if (compteur >= 3){
					for(int position = 0; position < compteur; position++){
						aSupprimer[4 - position][colonne] = true;
					}
				}
			}
			return aSupprimer ;
		}
		
		static void suppression (char [][] grille, boolean [][] aSupprimer) {
			//supprimer les combots et remplacer par '-'
			for (int ligne = 0; ligne < 5; ligne++){
				for (int colonne = 0; colonne < 5; colonne++){
					if (aSupprimer[ligne][colonne]) {
						grille[ligne][colonne] = '-';
					}
				}
			}
			
		}
		
		//fonction pour faire tomber la lettre et re remplir la case
		static void tomberRemplir(char[][]grille) {
			for (int colonne = 0; colonne < 5; colonne++) {
				boolean lettreTomber;
				do {
					lettreTomber = false;
					for(int ligne = 4; ligne > 0; ligne--) {
						if (grille[ligne][colonne] == '-' && grille[ligne - 1][colonne] != '-') {
							grille[ligne][colonne] = grille[ligne - 1][colonne];
							grille[ligne - 1][colonne] = '-';
							lettreTomber = true;
							}
					}
					if(grille[0][colonne] == '-') {
						grille[0][colonne] = genererCaractere();
						lettreTomber = true;
					}
				}while (lettreTomber);
			}
		}
		
		//fonction mettant fin � la partie si plus aucun combot existant dans le jeu
		static boolean fin(char[][]grille, boolean [][] aSupprimer){
			aSupprimer = combots(grille, aSupprimer) ;
			for (int ligne = 0 ; ligne < 5 ; ligne ++){
				for (int colonne = 0 ; colonne < 5 ; colonne ++) {
					if (aSupprimer[ligne][colonne] == true ){
						return false ;
					}
				}
			}
			return true ;
		}
	}