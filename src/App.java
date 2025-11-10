public class App {
    public static void main(String[] args) throws Exception {
        int altura = 0;
        boolean correcto = false;
        do {
            altura = Integer.parseInt(System.console().readLine("Por favor, introduzca la altura del reloj: "));
            if (altura % 2 == 0 || altura < 3) {
                correcto = false;
                System.out.println("Datos incorrecto debe introducir una altura impar mayor o igual que 3");
            } else {
                correcto = true;
            }
        } while (!correcto);
        System.out.println();
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < altura; j++) {
                System.out.print((j == i || j == altura - i - 1) ? "*"
                        : (j < altura - i - 1 && j > i || j < i && j > altura - i - 1) ? "*" : " ");
            }
            System.out.println();
        }
    }
}
