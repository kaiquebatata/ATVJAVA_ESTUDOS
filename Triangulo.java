public class Triangulo extends Forma {
    protected float base;
    protected float altura;

    public Triangulo(float b, float h) {
        this.base = b;
        this.altura = h;
    }

    @Override
    public float area() {
        return (base * altura) / 2;
    }

    @Override
    public float perimetro() {
        // Perímetro aproximado usando os lados (base e dois lados iguais via altura)
        // Como o diagrama não especifica os lados, retorna base + 2 lados estimados
        float lado = (float) Math.sqrt((base / 2) * (base / 2) + altura * altura);
        return base + 2 * lado;
    }

    @Override
    public void mostra() {
        System.out.println("\n--- Triângulo ---");
        System.out.printf("Base:      %.2f%n", base);
        System.out.printf("Altura:    %.2f%n", altura);
        System.out.printf("Área:      %.2f%n", area());
        System.out.printf("Perímetro: %.2f%n", perimetro());
    }
}
