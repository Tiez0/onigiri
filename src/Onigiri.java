
import java.util.List; // Precisamos importar a classe List para usar listas

public class Onigiri {

    // Usamos 'private' para proteger os dados (Encapsulamento)
    private String sabor;
    private String tipoArroz;
    private List<String> ingredientes; // Uma lista é ideal para vários ingredientes

    //CONSTRUTOR
    public Onigiri(String sabor, String tipoArroz, List<String> ingredientes) {
        this.sabor = sabor;
        this.tipoArroz = tipoArroz;
        this.ingredientes = ingredientes;
    }

    //MÉTODOS GETTERS E SETTERS
    //Permitem ler e alterar os atributos de forma controlada

    public String getSabor() {
        return this.sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getTipoArroz() {
        return this.tipoArroz;
    }

    public void setTipoArroz(String tipoArroz) {
        this.tipoArroz = tipoArroz;
    }

    public List<String> getIngredientes() {
        return this.ingredientes;
    }

    public void setIngredientes(List<String> ingredientes) {
        this.ingredientes = ingredientes;
    }

    //MEDTODO toString
    //Retorna uma representação em texto do objeto, útil para imprimir
    @Override
    public String toString() {
        return "Onigiri de " + this.sabor + "\n" +
                "  - Tipo de Arroz: " + this.tipoArroz + "\n" +
                "  - Ingredientes: " + this.ingredientes;
    }
}