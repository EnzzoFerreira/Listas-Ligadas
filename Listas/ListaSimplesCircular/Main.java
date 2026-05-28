package ListaSimplesCircular;
public class Main {
    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("     TESTES - ListaSimplesCircular<String>       ");
        System.out.println("=================================================\n");

        ListaSimplesCircular<String> lista = new ListaSimplesCircular<>();

        // ── 1. isVazia / getQuantidade em lista vazia ──────────────────────
        System.out.println("── 1. Lista recém-criada ─────────────────────────");
        System.out.println("isVazia()     : " + lista.isVazia());       // true
        System.out.println("getQuantidade(): " + lista.getQuantidade()); // 0
        System.out.println("toString()    : " + lista);                  // []
        System.out.println();

        // ── 2. guardeUmItemNoFinal ─────────────────────────────────────────
        System.out.println("── 2. guardeUmItemNoFinal ────────────────────────");
        try {
            lista.guardeUmItemNoFinal("B");
            lista.guardeUmItemNoFinal("C");
            lista.guardeUmItemNoFinal("D");
            System.out.println("Após inserir B, C, D no final: " + lista); // [B,C,D]
            System.out.println("getQuantidade(): " + lista.getQuantidade()); // 3
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 3. guardeUmItemNoInicio ────────────────────────────────────────
        System.out.println("── 3. guardeUmItemNoInicio ───────────────────────");
        try {
            lista.guardeUmItemNoInicio("A");
            System.out.println("Após inserir A no início: " + lista); // [A,B,C,D]
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 4. recupereItemDoInicio / recupereItemDoFinal ──────────────────
        System.out.println("── 4. Recuperar início e final ───────────────────");
        try {
            System.out.println("recupereItemDoInicio(): " + lista.recupereItemDoInicio()); // A
            System.out.println("recupereItemDoFinal() : " + lista.recupereItemDoFinal());  // D
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 5. tem() ───────────────────────────────────────────────────────
        System.out.println("── 5. tem() ──────────────────────────────────────");
        try {
            System.out.println("tem(\"C\")  : " + lista.tem("C")); // true
            System.out.println("tem(\"Z\")  : " + lista.tem("Z")); // false
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 6. clone / equals / hashCode ──────────────────────────────────
        System.out.println("── 6. clone(), equals(), hashCode() ─────────────");
        ListaSimplesCircular<String> copia =
            (ListaSimplesCircular<String>) lista.clone();
        System.out.println("Lista original: " + lista);
        System.out.println("Cópia clonada : " + copia);
        System.out.println("equals(copia) : " + lista.equals(copia));        // true
        System.out.println("hashCode igual: " +
            (lista.hashCode() == copia.hashCode()));                          // true
        System.out.println();

        // ── 7. removaItemDoInicio ──────────────────────────────────────────
        System.out.println("── 7. removaItemDoInicio ─────────────────────────");
        try {
            lista.removaItemDoInicio();
            System.out.println("Após remover início: " + lista); // [B,C,D]
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 8. removaItemDoFinal ───────────────────────────────────────────
        System.out.println("── 8. removaItemDoFinal ──────────────────────────");
        try {
            lista.removaItemDoFinal();
            System.out.println("Após remover final: " + lista); // [B,C]
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 9. equals com listas diferentes ───────────────────────────────
        System.out.println("── 9. equals com listas diferentes ───────────────");
        System.out.println("lista original: " + lista);
        System.out.println("cópia (antiga): " + copia);
        System.out.println("equals(copia) : " + lista.equals(copia)); // false
        System.out.println();

        // ── 10. Esvaziando a lista ─────────────────────────────────────────
        System.out.println("── 10. Esvaziando a lista ────────────────────────");
        try {
            while (!lista.isVazia()) {
                System.out.println("Removendo início... lista: " + lista);
                lista.removaItemDoInicio();
            }
            System.out.println("Lista após esvaziar: " + lista); // []
            System.out.println("isVazia(): " + lista.isVazia());  // true
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        // ── 11. Exceções esperadas ─────────────────────────────────────────
        System.out.println("── 11. Exceções esperadas ────────────────────────");
        try {
            lista.recupereItemDoInicio();
        } catch (Exception e) {
            System.out.println("recupereItemDoInicio() em lista vazia → " + e.getMessage());
        }
        try {
            lista.recupereItemDoFinal();
        } catch (Exception e) {
            System.out.println("recupereItemDoFinal()  em lista vazia → " + e.getMessage());
        }
        try {
            lista.removaItemDoInicio();
        } catch (Exception e) {
            System.out.println("removaItemDoInicio()   em lista vazia → " + e.getMessage());
        }
        try {
            lista.removaItemDoFinal();
        } catch (Exception e) {
            System.out.println("removaItemDoFinal()    em lista vazia → " + e.getMessage());
        }
        try {
            lista.guardeUmItemNoInicio(null);
        } catch (Exception e) {
            System.out.println("guardeUmItemNoInicio(null)            → " + e.getMessage());
        }
        try {
            lista.tem(null);
        } catch (Exception e) {
            System.out.println("tem(null)                             → " + e.getMessage());
        }

        System.out.println("\n=================================================");
        System.out.println("              Todos os testes concluídos!        ");
        System.out.println("=================================================");
    }
}