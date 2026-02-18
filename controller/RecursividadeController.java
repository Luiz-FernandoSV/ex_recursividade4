package controller;

public class RecursividadeController {
    public RecursividadeController() {
        super();
    }

    /*
     * 4. Crie uma função recursiva que exiba o total de elementos negativos de um
     * vetor de inteiros, de N
     * posições, passado como parâmetro:
     * - O código deve trazer como comentários:
     * - A condição de parada
     * - Como escrever a função para o termo n em função do termo anterior
     */

    public int ExibirNegativos(int[] vetor, int contador) {
        if (contador == vetor.length) {
            System.out.println("contador: "+contador);
            return 0;
            // condição de parada: se o contador passar da ultima posição retorna 0
        }
        if (vetor[contador] < 0) {
            return 1 + ExibirNegativos(vetor, contador + 1);
            // caso N < 0, retorna 1 + a próxima iteração
        }else{
            return ExibirNegativos(vetor, contador + 1);
            // caso N >= 0, faz o passo recursivo normal
        }
    }

    // Ex: {-10,-4,3,1,6,-8};
    // Contador: 0 e Length: 6
    /* 
        se vetor[contador] < 0:
            func(contador) = 1 + func(vetor,contador+1); 
        senao:
            func(contador) = func(vetor,contador+1);

    */
}
