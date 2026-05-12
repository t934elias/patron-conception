// package portillon;

// public class PortillonTest {
//     public static void main(String[] args) {
//         System.out.println("===== TEST DU PORTILLON =====");

//         Portillon portillon = new Portillon();
//         System.out.println("État initial : " + portillon.getIntitule());

//         VuePortillon vue = new VuePortillon(portillon);
//         System.out.println("Vue initiale : " + vue.getText());

//         System.out.println("\n>>> Insertion d'un jeton...");
//         portillon.jeton();
//         System.out.println("État après jeton : " + portillon.getIntitule());
//         System.out.println("Vue après jeton : " + vue.getText());

//         System.out.println("\n>>> Tentative de pousser...");
//         portillon.pousser();
//         System.out.println("État après pousser : " + portillon.getIntitule());
//         System.out.println("Vue après pousser : " + vue.getText());

//         System.out.println("\n>>> Pousser à nouveau...");
//         portillon.pousser();
//         System.out.println("État final : " + portillon.getIntitule());
//         System.out.println("Vue finale : " + vue.getText());

//         System.out.println("\n===== LANCEMENT DE L'INTERFACE =====");
//         new PortillonGUI();
//     }
// }

