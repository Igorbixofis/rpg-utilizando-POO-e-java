public class mago extends Personagem{
    private String nome;

   public mago () {}
    public mago(String nome) {       arqueiro arqueiro = new arqueiro(  100, 20*3,40, "jorge ");

       guerreiro guerreiro = new guerreiro( 100,50,80, "rambo" );

       mago mago = new mago(100,80,50,"juvenal");

        mago.atacar(guerreiro.getDefesa());

        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public mago(int vida, int dano, int defesa, String nome) {
        super(vida, dano, defesa);
        this.nome = nome;
    }

    public int atacar(int defesa) {
        return 80;
    }
    public int receberDano(int dano){
       return 50 - dano;
    }
    public int mostrarStatus(){
       return getVida();
    }
}
