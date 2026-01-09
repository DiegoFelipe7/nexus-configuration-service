package co.com.nexus.r2dbc.documenttype;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface DocumentTypeReactiveRepository extends ReactiveCrudRepository<DocumentType, UUID>, ReactiveQueryByExampleExecutor<DocumentType>, ReactiveSortingRepository<DocumentType, UUID> {
    Flux<DocumentType> findAllBy(Pageable pageable);
}
