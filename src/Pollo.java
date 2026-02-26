public class Pollo {
    private String color;
    enum Sexo {M, F}
    private Sexo sexo;
    private double peso;
    private int edad;

    public Pollo(String color, Sexo sexo, double peso, int edad) {
        this.color = color;
        this.sexo = sexo;
        this.peso = peso;
        this.edad = edad;
    }

    public Pollo() {
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Pollo{" +
                "color='" + color + '\'' +
                ", sexo=" + sexo +
                ", peso=" + peso +
                ", edad=" + edad +
                '}';
    }
}
