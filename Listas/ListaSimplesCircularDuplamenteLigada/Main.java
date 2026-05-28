package ListaSimplesCircularDuplamenteLigada;
public class Main
{
    public static void main(String[] args)
    {
        try
        {
            ListaSimplesCircularDuplamenteLigada<Integer>
                lista =
                new ListaSimplesCircularDuplamenteLigada<Integer>();

            System.out.println(
                "Lista vazia:");
            System.out.println(
                lista.isVazia());

            lista.guardeUmItemNoInicio(10);

            System.out.println(
                "\nDepois de inserir 10 no inicio:");
            System.out.println(lista);

            lista.guardeUmItemNoInicio(5);

            System.out.println(
                "\nDepois de inserir 5 no inicio:");
            System.out.println(lista);

            lista.guardeUmItemNoFinal(20);

            System.out.println(
                "\nDepois de inserir 20 no final:");
            System.out.println(lista);

            lista.guardeUmItemNoFinal(30);

            System.out.println(
                "\nDepois de inserir 30 no final:");
            System.out.println(lista);

            System.out.println(
                "\nQuantidade:");
            System.out.println(
                lista.getQuantidade());

            System.out.println(
                "\nPrimeiro item:");
            System.out.println(
                lista.recupereItemDoInicio());

            System.out.println(
                "\nUltimo item:");
            System.out.println(
                lista.recupereItemDoFinal());

            System.out.println(
                "\nTem 20?");
            System.out.println(
                lista.tem(20));

            System.out.println(
                "\nTem 100?");
            System.out.println(
                lista.tem(100));

            lista.removaItemDoInicio();

            System.out.println(
                "\nDepois de remover inicio:");
            System.out.println(lista);

            lista.removaItemDoFinal();

            System.out.println(
                "\nDepois de remover final:");
            System.out.println(lista);

            lista.removaItemDoInicio();

            System.out.println(
                "\nDepois de remover inicio novamente:");
            System.out.println(lista);

            lista.removaItemDoFinal();

            System.out.println(
                "\nDepois de remover tudo:");
            System.out.println(lista);

            System.out.println(
                "\nLista vazia:");
            System.out.println(
                lista.isVazia());
        }
        catch (Exception erro)
        {
            System.out.println(
                "Erro: " +
                erro.getMessage());
        }
    }
}