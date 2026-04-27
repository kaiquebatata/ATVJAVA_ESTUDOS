public class Circunferencia extends Forma {
    private float raio;

    public Circunferencia(float r) {
        this.raio = r;
    }

    public void setCircunferencia(float r) {
        this.raio = r;
    }

    public float getCircunferencia() {
        return raio;
    }

    @Override
    public float area() {
        return (float) (Math.PI * raio * raio);
    }

    @Override
    public float perimetro() {
        return (float) (2 * Math.PI * raio);
    }

    @Override
    public void mostra() {
        System.out.println("\n--- Circunferência ---");
        System.out.printf("Raio:      %.2f%n", raio);
        System.out.printf("Área:      %.2f%n", area());
        System.out.printf("Perímetro: %.2f%n", perimetro());
    }
}
