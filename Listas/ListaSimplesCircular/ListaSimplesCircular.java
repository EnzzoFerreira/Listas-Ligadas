package ListaSimplesCircular;
import java.lang.reflect.*;

public class ListaSimplesCircular<X>
{
    private class No
    {
        private X  info;
        private No prox;

        public No (X i, No p)
        {
            this.info = i;
            this.prox = p;
        }

        public No (X i)
        {
            this.info = i;
            this.prox = null;
        }

        public X getInfo ()
        {
            return this.info;
        }

        public No getProx ()
        {
            return this.prox;
        }

        public void setInfo (X i)
        {
            this.info = i;
        }

        public void setProx (No p)
        {
            this.prox = p;
        }
    }

    private No primeiro;

    public ListaSimplesCircular ()
    {
        this.primeiro = null;
    }

    private X meuCloneDeX (X x)
    {
        X ret = null;

        try
        {
            Class<?> classe         = x.getClass();
            Class<?>[] tipoDosParms = null;
            Method metodo           =
                classe.getMethod("clone",tipoDosParms);
            Object[] parms          = null;

            ret = (X)metodo.invoke(x,parms);
        }
        catch(NoSuchMethodException erro){}
        catch(IllegalAccessException erro){}
        catch(InvocationTargetException erro){}

        return ret;
    }

    public void guardeUmItemNoInicio (X i)
        throws Exception
    {
        if (i == null)
            throw new Exception(
                "Informacao ausente");

        X inserir = null;

        if (i instanceof Cloneable)
            inserir = meuCloneDeX(i);
        else
            inserir = i;

        if (this.primeiro == null)
        {
            this.primeiro = new No(inserir);

            this.primeiro.setProx(this.primeiro);

            return;
        }

        No ultimo = this.primeiro;

        while (ultimo.getProx() != this.primeiro)
            ultimo = ultimo.getProx();

        No novo = new No(inserir);

        novo.setProx(this.primeiro);

        this.primeiro = novo;

        ultimo.setProx(this.primeiro);
    }

    public void guardeUmItemNoFinal (X i)
        throws Exception
    {
        if (i == null)
            throw new Exception(
                "Informacao ausente");

        X inserir = null;

        if (i instanceof Cloneable)
            inserir = meuCloneDeX(i);
        else
            inserir = i;

        if (this.primeiro == null)
        {
            this.primeiro = new No(inserir);

            this.primeiro.setProx(this.primeiro);
        }
        else
        {
            No atual = this.primeiro;

            while (atual.getProx() != this.primeiro)
                atual = atual.getProx();

            No novo = new No(inserir);

            novo.setProx(this.primeiro);

            atual.setProx(novo);
        }
    }

    public X recupereItemDoInicio ()
        throws Exception
    {
        if (this.primeiro == null)
            throw new Exception("Nada a obter");

        X ret = this.primeiro.getInfo();

        if (ret instanceof Cloneable)
            ret = meuCloneDeX(ret);

        return ret;
    }

    public X recupereItemDoFinal ()
        throws Exception
    {
        if (this.primeiro == null)
            throw new Exception("Nada a obter");

        No atual = this.primeiro;

        while (atual.getProx() != this.primeiro)
            atual = atual.getProx();

        X ret = atual.getInfo();

        if (ret instanceof Cloneable)
            ret = meuCloneDeX(ret);

        return ret;
    }

    public void removaItemDoInicio ()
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

        No atual = this.primeiro;

        while (atual.getProx() != this.primeiro)
            atual = atual.getProx();

        this.primeiro =
            this.primeiro.getProx();

        atual.setProx(this.primeiro);
    }

    public void removaItemDoFinal ()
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
    }

    public int getQuantidade ()
    {
        if (this.primeiro == null)
            return 0;

        No atual = this.primeiro;

        int ret = 0;

        while (atual.getProx() != this.primeiro)
        {
            ret++;
            atual = atual.getProx();
        }

        ret++;

        return ret;
    }

    public boolean tem (X i)
        throws Exception
    {
        if (i == null)
            throw new Exception(
                "Informacao ausente");

        if (this.primeiro == null)
            return false;

        No atual = this.primeiro;

        do
        {
            if (i.equals(atual.getInfo()))
                return true;

            atual = atual.getProx();

        }
        while (atual != this.primeiro);

        return false;
    }

    public boolean isVazia ()
    {
        return this.primeiro == null;
    }

    public String toString ()
    {
        if (this.primeiro == null)
            return "[]";

        String ret = "[";

        No atual = this.primeiro;

        while (atual.getProx() != this.primeiro)
        {
            ret += atual.getInfo() + ",";

            atual = atual.getProx();
        }

        ret += atual.getInfo();

        return ret + "]";
    }

    public boolean equals (Object obj)
    {
        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (this.getClass() != obj.getClass())
            return false;

        ListaSimplesCircular<X> lista =
            (ListaSimplesCircular<X>)obj;

        if (this.primeiro == null &&
            lista.primeiro == null)
            return true;

        if (this.primeiro == null ||
            lista.primeiro == null)
            return false;

        No atualThis  = this.primeiro;
        No atualLista = lista.primeiro;

        do
        {
            if (!atualThis.getInfo().equals(
                 atualLista.getInfo()))
                return false;

            atualThis  = atualThis.getProx();
            atualLista = atualLista.getProx();

        }
        while (atualThis != this.primeiro &&
               atualLista != lista.primeiro);

        return atualThis == this.primeiro &&
               atualLista == lista.primeiro;
    }

    public int hashCode ()
    {
        final int PRIMO = 13;

        int ret = 666;

        if (this.primeiro == null)
            return ret;

        No atual = this.primeiro;

        while (atual.getProx() != this.primeiro)
        {
            ret = PRIMO * ret +
                atual.getInfo().hashCode();

            atual = atual.getProx();
        }

        ret = PRIMO * ret +
            atual.getInfo().hashCode();

        if (ret < 0)
            ret = -ret;

        return ret;
    }

    public ListaSimplesCircular
        (ListaSimplesCircular<X> modelo)
        throws Exception
    {
        if (modelo == null)
            throw new Exception(
                "Modelo ausente");

        if (modelo.primeiro == null)
            return;

        this.primeiro =
            new No(modelo.primeiro.getInfo());

        No atualThis   = this.primeiro;
        No atualModelo = modelo.primeiro;

        while (atualModelo.getProx() !=
               modelo.primeiro)
        {
            atualModelo =
                atualModelo.getProx();

            No novo =
                new No(atualModelo.getInfo());

            atualThis.setProx(novo);

            atualThis =
                atualThis.getProx();
        }

        atualThis.setProx(this.primeiro);
    }

    public Object clone ()
    {
        ListaSimplesCircular<X> ret = null;

        try
        {
            ret =
              new ListaSimplesCircular<X>(this);
        }
        catch (Exception erro){}

        return ret;
    }
}