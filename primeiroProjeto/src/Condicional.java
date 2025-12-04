public class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2000;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";


        if(anoDeLancamento >= 2022){
            System.out.println("Lançamentos que o pessoal está gostando");
        } else {
            System.out.println("Filmes antes de 1999 que o pessoal está gostando");
        }

        if (incluidoNoPlano == true || tipoPlano.equals("plus")){
            System.out.println("Está incluso no plano");
        }
    }
}



/*switch (expressão) {
        case valor1:
        // código a ser executado se a expressão for igual a valor1
        break;
        case valor2:
        // código a ser executado se a expressão for igual a valor2
        break;
        case valor3:
        // código a ser executado se a expressão for igual a valor3
        break;
        ...
default:
        // código a ser executado se a expressão não for igual a nenhum valor
        break;
        }*/