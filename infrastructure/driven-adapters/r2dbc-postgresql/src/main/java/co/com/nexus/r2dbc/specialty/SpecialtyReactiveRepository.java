package co.com.nexus.r2dbc.specialty;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import java.util.UUID;

public interface SpecialtyReactiveRepository extends ReactiveCrudRepository<Specialty, UUID>, ReactiveQueryByExampleExecutor<Specialty> {
}
