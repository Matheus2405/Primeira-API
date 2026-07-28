package cadastro.primeira_api;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import cadastro.primeira_api.base;
import org.yaml.snakeyaml.tokens.Token;

public interface Repositorio extends JpaRepository<cadastro.primeira_api.base,Id> {

    }

