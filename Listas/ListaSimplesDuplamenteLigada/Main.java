package ListaSimplesDuplamenteLigada;

public class Main {
    public static void main(String[] args) {
        try {

            ListaSimplesDuplamenteLigada<Integer> lista =
                    new ListaSimplesDuplamenteLigada<>();

            // Inserindo elementos
            lista.guardeUmItemNoInicio(10);
            lista.guardeUmItemNoInicio(5);
            lista.guardeUmItemNoFinal(20);
            lista.guardeUmItemNoFinal(30);

            System.out.println("Lista: " + lista);

            // Recuperando elementos
            System.out.println("Primeiro item: " +
                    lista.recupereItemDoInicio());

            System.out.println("Ultimo item: " +
                    lista.recupereItemDoFinal());

            // Quantidade
            System.out.println("Quantidade de itens: " +
                    lista.getQuantidade());

            // Verificando se existe
            System.out.println("Tem o numero 20? " +
                    lista.tem(20));

            System.out.println("Tem o numero 100? " +
                    lista.tem(100));

            // Recuperando anterior
            System.out.println("Anterior do 20: " +
                    lista.recupereAnteriorDe(20));

            System.out.println("Anterior da posição 2: " +
                    lista.recupereAnteriorDaPosicao(2));

            // Removendo início
            lista.removaItemDoInicio();
            System.out.println("\nApós remover do início:");
            System.out.println(lista);

            // Removendo final
            lista.removaItemDoFinal();
            System.out.println("\nApós remover do final:");
            System.out.println(lista);

            // Inserindo repetidos
            lista.guardeUmItemNoFinal(20);
            lista.guardeUmItemNoFinal(20);

            System.out.println("\nLista com repetidos:");
            System.out.println(lista);

            // Removendo item indicado
            lista.removaItemIndicado(20);

            System.out.println("\nApós remover todos os 20:");
            System.out.println(lista);

            // Inserindo mais elementos
            lista.guardeUmItemNoFinal(40);
            lista.guardeUmItemNoFinal(50);

            System.out.println("\nLista atual:");
            System.out.println(lista);

            // Removendo por posição
            lista.removaItemIndicado(1);

            System.out.println("\nApós remover posição 1:");
            System.out.println(lista);

            // Clone
            ListaSimplesDuplamenteLigada<Integer> clone =
                    (ListaSimplesDuplamenteLigada<Integer>) lista.clone();

            System.out.println("\nClone da lista:");
            System.out.println(clone);

            // Equals
            System.out.println("\nLista é igual ao clone? " +
                    lista.equals(clone));

            // HashCode
            System.out.println("HashCode da lista: " +
                    lista.hashCode());

            // Lista vazia?
            System.out.println("Lista está vazia? " +
                    lista.isVazia());

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}