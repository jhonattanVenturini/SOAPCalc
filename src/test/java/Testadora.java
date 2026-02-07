import br.com.senai.s042.service.Divisão;
import br.com.senai.s042.service.Multiplicacao;
import br.com.senai.s042.service.Soma;
import br.com.senai.s042.service.Subtracao;

void main() {
    Soma soma1 = new Soma();
    soma1.apresentarResultado(15, 23);
    System.out.println(soma1.calcular(15, 23));

    Divisão divisao1 = new Divisão();
    divisao1.apresentarResultado(24 , 35);
    System.out.println(divisao1.calcular(24 , 23));

    Multiplicacao multi1 = new Multiplicacao();
    multi1.apresentarResultado(5,9);
    System.out.println(multi1.calcular(5,9));

    Subtracao sub1 = new Subtracao();
    sub1.apresentarResultado(8, 7);
    System.out.println(sub1.calcular(8, 7));

}