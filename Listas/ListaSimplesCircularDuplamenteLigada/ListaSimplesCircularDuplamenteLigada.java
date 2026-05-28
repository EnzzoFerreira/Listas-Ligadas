package ListaSimplesCircularDuplamenteLigada;
import java.lang.reflect.*;

public class ListaSimplesCircularDuplamenteLigada<X>
{
    private class No
    {
        private X info;
        private No prox;
        private No ant;

        public No(X i, No p, No a)
        {
            this.info = i;
            this.prox = p;
            this.ant  = a;
        }

        public No(X i)
        {
            this.info = i;
            this.prox = null;
            this.ant  = null;
        }

        public X getInfo()
        {
            return this.info;
        }

        public No getProx()
        {
            return this.prox;
        }

        public No getAnt()
        {
            return this.ant;
        }

        public void setInfo(X i)
        {
            this.info = i;
        }

        public void setProx(No p)
        {
            this.prox = p;
        }

        public void setAnt(No a)
        {
            this.ant = a;
        }
    }

    private No primeiro;

    public ListaSimplesCircularDuplamenteLigada()
    {
        this.primeiro = null;
    }

    private X meuCloneDeX(X x)
    {
        X ret = null;

        try
        {
            Class<?> classe = x.getClass();

            Method metodo =
                classe.getMethod("clone");

            ret = (X)metodo.invoke(x);
        }
        catch(Exception erro){}

        return ret;
    }

    public void guardeUmItemNoInicio(X i)
        throws Exception
    {
        if (i == null)
            throw new Exception(
                "Informacao ausente");

        X inserir;

        if (i instanceof Cloneable)
            inserir = meuCloneDeX(i);
        else
            inserir = i;

        if (this.primeiro == null)
        {
            this.primeiro =
                new No(inserir);

            this.primeiro.setProx(
                this.primeiro);

            this.primeiro.setAnt(
                this.primeiro);

            return;
        }

        No ultimo = this.primeiro;

        while (ultimo.getProx() !=
               this.primeiro)
            ultimo = ultimo.getProx();

        No novo = new No(inserir);

        novo.setProx(this.primeiro);
        novo.setAnt(ultimo);

        ultimo.setProx(novo);

        this.primeiro.setAnt(novo);

        this.primeiro = novo;
    }

    public void guardeUmItemNoFinal(X i)
        throws Exception
    {
        if (i == null)
            throw new Exception(
                "Informacao ausente");

        X inserir;

        if (i instanceof Cloneable)
            inserir = meuCloneDeX(i);
        else
            inserir = i;

        if (this.primeiro == null)
        {
            this.primeiro =
                new No(inserir);

            this.primeiro.setProx(
                this.primeiro);

            this.primeiro.setAnt(
                this.primeiro);

            return;
        }

        No ultimo = this.primeiro;

        while (ultimo.getProx() !=
               this.primeiro)
            ultimo = ultimo.getProx();

        No novo = new No(inserir);

        novo.setProx(this.primeiro);
        novo.setAnt(ultimo);

        ultimo.setProx(novo);

        this.primeiro.setAnt(novo);
    }

    public X recupereItemDoInicio()
        throws Exception
    {
        if (this.primeiro == null)
            throw new Exception(
                "Nada a obter");

        X ret =
            this.primeiro.getInfo();

        if (ret instanceof Cloneable)
            ret = meuCloneDeX(ret);

        return ret;
    }

    public X recupereItemDoFinal()
        throws Exception
    {
        if (this.primeiro == null)
            throw new Exception(
                "Nada a obter");

        No atual = this.primeiro;

        while (atual.getProx() !=
               this.primeiro)
            atual = atual.getProx();

        X ret = atual.getInfo();

        if (ret instanceof Cloneable)
            ret = meuCloneDeX(ret);

        return ret;
    }

    public void removaItemDoInicio()
        throws Exception
    {
        if (this.primeiro == null)
            throw new Exception(
                "Nada a remover");

        if (this.primeiro.getProx() ==
            this.primeiro)
        {
            this.primeiro = null;
            return;
        }

        No ultimo = this.primeiro;

        while (ultimo.getProx() !=
               this.primeiro)
            ultimo = ultimo.getProx();

        this.primeiro =
            this.primeiro.getProx();

        this.primeiro.setAnt(ultimo);

        ultimo.setProx(this.primeiro);
    }

    public void removaItemDoFinal()
        throws Exception
    {
        if (this.primeiro == null)
            throw new Exception(
                "Nada a remover");

        if (this.primeiro.getProx() ==
            this.primeiro)
        {
            this.primeiro = null;
            return;
        }

        No atual;

        for (atual = this.primeiro;
             atual.getProx().getProx() !=
             this.primeiro;
             atual = atual.getProx())
            ;

        atual.setProx(this.primeiro);

        this.primeiro.setAnt(atual);
    }

    public int getQuantidade()
    {
        if (this.primeiro == null)
            return 0;

        No atual = this.primeiro;

        int ret = 0;

        while (atual.getProx() !=
               this.primeiro)
        {
            ret++;

            atual = atual.getProx();
        }

        ret++;

        return ret;
    }

    public boolean tem(X i)
        throws Exception
    {
        if (i == null)
            throw new Exception(
                "Informacao ausente");

        if (this.primeiro == null)
            return false;

        No atual = this.primeiro;

        while (atual.getProx() !=
               this.primeiro)
        {
            if (i.equals(
                atual.getInfo()))
                return true;

            atual = atual.getProx();
        }

        if (i.equals(atual.getInfo()))
            return true;

        return false;
    }

    public boolean isVazia()
    {
        return this.primeiro == null;
    }

    public String toString()
    {
        if (this.primeiro == null)
            return "[]";

        String ret = "[";

        No atual = this.primeiro;

        while (atual.getProx() !=
               this.primeiro)
        {
            ret += atual.getInfo()
                + ",";

            atual = atual.getProx();
        }

        ret += atual.getInfo();

        return ret + "]";
    }
}