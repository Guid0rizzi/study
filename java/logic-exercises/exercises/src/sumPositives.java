import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class sumPositives {

    /*
    * Exercício 1 — Soma dos números positivos
Fácil

Você receberá um array de números inteiros.

Sua tarefa é somar somente os números maiores que zero.

Exemplo:

Entrada: [2, -5, 10, -3, 4]

Saída esperada: 16

Regras:
- Ignorar números negativos.
- Ignorar zeros.
- Percorrer o array inteiro.
O que praticar: condicionais, arrays e acumuladores.*/


    //Integer [] arr = {-4, 3, -9, 0, 4, 1};

    public static void main(String[] args) {
        ArrayList arr  = new ArrayList<>();
        arr.add(2);
        arr.add(-5);
        arr.add(10);
        arr.add(-3);
        arr.add(4);

    plusMinus(arr);
    }
    public static void plusMinus(List<Integer> arr) {
        int sum = 0;
       for(int i = 0; i < arr.size(); i++)
           if (arr.get(i) > 0) {
               sum += arr.get(i);
           }
        System.out.println(sum);

    }
}