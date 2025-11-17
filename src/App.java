public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer
                .parseInt(System.console().readLine("Introduzca la altura de la A (un número mayor o igual a 3): "));
        if (altura >= 3) {
            int alturaPalito = Integer
                    .parseInt(System.console().readLine("Introduce la fila del palito horizontal (entre 2 y 6): "));
            if (alturaPalito > 1 && alturaPalito < altura) {
                for (int i = 1; i <= altura; i++) {
                    for (int j = 0; j < altura - i; j++) {
                        System.out.print(" ");
                    }
                    for (int j = 0; j < i * 2 - 1; j++) {
                        if (j == 0 || j == i * 2 - 2 || i == alturaPalito) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
            } else {
                System.out.println("La fila introducida no es correcta.");
            }

        } else {
            System.out.println("La altura introducida no es correcta.");
        }

    }
}
