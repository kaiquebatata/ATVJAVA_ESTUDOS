public class Retangulo extends Triangulo {

    public Retangulo(float b, float a) {
        super(b, a);
    }

    @Override
    public float area() {
        return base * altura;
    }

    @Override
    public float perimetro() {
        return (base * altura) * 2; // conforme enunciado (mesmo sendo incorreto matematicamente)
    }

    @Override
    public void mostra() {
        System.out.println("\n--- RETÂNGULO ---");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + area());
        System.out.println("Perímetro: " + perimetro());
    }
}
