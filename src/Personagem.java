public class Personagem  {
    private String nome;
    private int vida;
    private int dano;

    public Personagem (){}
    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public int getDefesa() {
        return defesa;
    }

    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }

    public Personagem(int vida, int dano, int defesa) {
        this.vida = vida;
        this.dano = dano;
        this.defesa = defesa;
    }

    private int defesa;


}
