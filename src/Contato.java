package src;

// contato.java
public class Contato {

    private int id; // identificador único
    private String nome; // nome
    private String telefone; // telefone
    private String email; // email

    // construtor completo
    public Contato(int id, String nome, String telofone, String email) {
        this.id = id;
        this.nome = nome;
        this.telefone = telofone;
        this.email = email;
    }

    // construtor sem id
    public Contato(String nome, String telefone, String email) {
        this(0, nome, telefone, email);
    }

    // Getters e Setters - exemplo de encapsulamento
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Contato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", telefone='" + telefone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
