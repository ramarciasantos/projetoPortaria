public  class Portaria {
    String nome;
    int idade;

    public Portaria(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void autorizar() {
        this.nome = nome;
        this.idade = idade;

        if (idade < 18) {
            IO.println("====SUA ENTRADA FOI NEGADA !" + this.nome);

        } else if (idade >= 18 && idade <= 59) {
            IO.println("===== SUA ENTRADA FOI AUTORIZADA ! ");

        } else {
            IO.println("Autorização NEGADA voçê pertence ao grupo de risco");
        }
    }

    public String getnome() {
        return nome;
    }

    public int getidade() {
        return idade;
    }

    public void setnome(String nome) {
        if (!nome.equals(""))
            this.nome = nome;
    }

    public void setidade(int idade) {
        if (idade >= 0)
            this.idade = idade;
    }

    @Override
    public String toString() {
        String status;

        if (this.idade < 18) {
            status = "NEGADO (MENOR DE IDADE)";
        } else if (this.idade >= 60) {
            status = "NEGADO (GRUPO DE RISCO)";
        } else {
            status = "AUTORIZADO";
        }

        return "Visitante: " + nome + " | Idade: " + idade + " | Status: " + status;
    }

}