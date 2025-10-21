public class VerificadorBalanceo {

    public static boolean estaBalanceado(String texto) {
        PilaADT<Character> pilaLlaves = new PilaADT<>();

        for (char simbolo : texto.toCharArray()) {
            if (simbolo == '{') {
                pilaLlaves.push(simbolo);
            } else if (simbolo == '}') {
                if (pilaLlaves.isEmpty()) {
                    return false;
                }
                pilaLlaves.pop();
            }
        }
        return pilaLlaves.isEmpty();
    }

    public static void main(String[] args) {
        String codigo  = """
        public class Ejemplo {
            public void metodo() {
                int x = 10;
                if (x > 0) {
                    System.out.println(x);
                }
            }
        }
        """ ;

        if (estaBalanceado(codigo)) {
            System.out.println("Esta balanceado");
        } else {
            System.out.println("No esta Balanceado.");
        }
    }
}
