public class Notas {
    private double exercicios[];
    private double pesoExercicio = 0.2;
    private double notasExercicios[];
    private double provas[];
    private double pesoProva = 0.6;
    private double notasProvas[];
    private double trabalho;

    //ArmazenaNotas
    public Notas(double exercicios[], double provas[], double trabalho) {
        this.exercicios = exercicios;
        this.provas = provas;
        this.trabalho = trabalho;
    }
    //CalculaProva
    public void calculaProva () {
        for (int i = 0; i < provas.length; i++) {
            notasProvas[i] = provas[i] * pesoProva;
        }
    }
    //CalculaExercicios
    public void calculaExercicios () {
        for (int i = 0; i < exercicios.length; i++) {
            notasExercicios[i] = exercicios[i] * pesoExercicio;
        }
    }
    //SomaNotas
    public double somaNotas () {
        double soma = 0;
        for (int i = 0; i < notasExercicios.length; i++) {
            soma += notasExercicios[i];
        }
        for (int i = 0; i < notasProvas.length; i++) {
            soma += notasProvas[i];
        }
        soma += trabalho;
        return soma;
    }
}
