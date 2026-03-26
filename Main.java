import java.util.HashMap;
import java.util.Map;

// 1. Interface Flyweight
interface Forma {
    void desenhar(int x, int y);
}

// 2. ConcreteFlyweight
class Circulo implements Forma {
    private String cor; // estado intrínseco

    public Circulo(String cor) {
        this.cor = cor;
        System.out.println("Criando um círculo da cor: " + cor);
    }

    @Override
    public void desenhar(int x, int y) {
        System.out.println("Desenhando Círculo [Cor: " + cor + ", x: " + x + ", y: " + y + "]");
    }
}

// 3. FlyweightFactory
class FormaFactory {
    private static final Map<String, Forma> circulosMap = new HashMap<>();

    public static Forma getCirculo(String cor) {
        Circulo circulo = (Circulo) circulosMap.get(cor);

        if (circulo == null) {
            circulo = new Circulo(cor);
            circulosMap.put(cor, circulo);
        }

        return circulo;
    }

    // método pra acessar o total (resolve o erro do private)
    public static int getTotalCirculos() {
        return circulosMap.size();
    }
}

// 4. Main (classe principal)
public class Main {
    private static final String[] CORES = {"Vermelho", "Verde", "Azul"};

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {
            String corAleatoria = CORES[(int) (Math.random() * CORES.length)];

            Forma circulo = FormaFactory.getCirculo(corAleatoria);

            int x = (int) (Math.random() * 100);
            int y = (int) (Math.random() * 100);

            circulo.desenhar(x, y);
        }

        System.out.println("\nResumo:");
        System.out.println("Círculos desenhados na tela: 10");
        System.out.println("Instâncias reais criadas na memória RAM: " + FormaFactory.getTotalCirculos());
    }
}
