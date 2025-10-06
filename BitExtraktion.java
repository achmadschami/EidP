public class BitExtraktion {

	public static void main(String[] args) {
        
        if (args.length != 3) {
            System.out.println("Bitte geben Sie genau 3 Argumente ein: x, y und a");
            return;
        }

        int x = Integer.parseInt(args[0]);
        int y = Integer.parseInt(args[1]);
        int a = Integer.parseInt(args[2]);

        if (x < 0 || x > 31 || y < 0 || y > 31 || x == y || a < 0 || a >= Math.pow(2, 31)) {
            System.out.println("Ungültige Eingabewerte. Es gilt: 0 ≤ x, y ≤ 31, x ≠ y, 0 ≤ a < 2^31.");
            return;
        }

        int bitX = (a >> x) & 1;  
        int bitY = (a >> y) & 1;  

      
        int summe = bitX + bitY;
        System.out.println(summe);
    }
}