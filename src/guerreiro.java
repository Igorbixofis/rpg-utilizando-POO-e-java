public class guerreiro extends Personagem{

    public guerreiro (){}
    public guerreiro(String nome) {
        this.nome = nome;
    }

    public guerreiro(int vida, int dano, int defesa, String nome) {
        super(vida, dano, defesa);
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    private String nome;


public void atacar() {

}
public void receberDano(int dano){}


    public int mostrarStatus(){
    return getVida();
}
}

