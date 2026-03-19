public class arqueiro extends Personagem{
    private String nome;

    public arqueiro (){}
    public arqueiro(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public arqueiro(int vida, int dano, int defesa, String nome) {
        super(vida, dano, defesa);
        this.nome = nome;
    }

    public int atacar() {

        return 20*3;
    }
    public int receberDano(int dano){
        return  dano - 40;
    }
    public int mostrarStatus(){
        return  getVida();
    }

}
