import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DemandeDemo {

    // enum : un nombre fixe de valeurs possibles
    enum Statut { SOUMISE, VALIDEE, REJETEE }

    // record : donnees immuables, avec une verification a la creation
    record Ligne(String designation, int quantite, BigDecimal prixEstime) {
        Ligne {
            if (quantite <= 0) {
                throw new IllegalArgumentException("La quantite doit etre positive");
            }
        }

        BigDecimal total() {
            return prixEstime.multiply(BigDecimal.valueOf(quantite));
        }
    }

    // classe : les donnees sont privees, seules les methodes y touchent
    static class Demande {
        private final String numero;
        private final List<Ligne> lignes;
        private Statut statut = Statut.SOUMISE;

        Demande(String numero, List<Ligne> lignes) {
            if (lignes.isEmpty()) {
                throw new IllegalArgumentException("Une demande doit avoir au moins une ligne");
            }
            this.numero = numero;
            this.lignes = List.copyOf(lignes);
        }

        BigDecimal montantEstime() {
            return lignes.stream()
                    .map(Ligne::total)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        void valider() {
            if (statut != Statut.SOUMISE) {
                throw new IllegalStateException("Seule une demande SOUMISE peut etre validee");
            }
            statut = Statut.VALIDEE;
        }

        String getNumero() { return numero; }
        Statut getStatut() { return statut; }
    }

    // interface : le contrat, sans dire comment c'est fait
    interface DemandeRepository {
        void enregistrer(Demande demande);
        Optional<Demande> trouverParNumero(String numero);
    }

    // une implementation du contrat (ici en memoire ; avec Spring ce sera PostgreSQL)
    static class DemandeRepositoryMemoire implements DemandeRepository {
        private final Map<String, Demande> stockage = new HashMap<>();

        @Override
        public void enregistrer(Demande demande) {
            stockage.put(demande.getNumero(), demande);
        }

        @Override
        public Optional<Demande> trouverParNumero(String numero) {
            return Optional.ofNullable(stockage.get(numero));
        }
    }

    public static void main(String[] args) {
        DemandeRepository repo = new DemandeRepositoryMemoire();

        Demande d = new Demande("DA-2026-0001", List.of(
                new Ligne("Ramette de papier A4", 50, new BigDecimal("3500.00")),
                new Ligne("Cartouche d'encre HP", 8, new BigDecimal("25000.00"))));
        repo.enregistrer(d);

        System.out.println("Montant estime : " + d.montantEstime());
        d.valider();
        System.out.println("Statut : " + d.getStatut());

        try {
            d.valider();
        } catch (IllegalStateException e) {
            System.out.println("Refuse : " + e.getMessage());
        }

        try {
            new Ligne("Stylo", -5, new BigDecimal("100"));
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }

        System.out.println("Retrouvee : "
                + repo.trouverParNumero("DA-2026-0001").map(Demande::getStatut).orElse(null));
        System.out.println("DA-9999 absente ? " + repo.trouverParNumero("DA-9999").isEmpty());
    }
}