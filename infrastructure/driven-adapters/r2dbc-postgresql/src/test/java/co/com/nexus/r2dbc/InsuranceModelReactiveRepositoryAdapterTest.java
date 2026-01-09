package co.com.nexus.r2dbc;

import co.com.nexus.r2dbc.insurance.InsuranceReactiveRepository;
import co.com.nexus.r2dbc.insurance.InsuranceReactiveRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.Example;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InsuranceModelReactiveRepositoryAdapterTest {
    // TODO: change four you own tests

    @InjectMocks
    InsuranceReactiveRepositoryAdapter repositoryAdapter;

    @Mock
    InsuranceReactiveRepository repository;

    @Mock
    ObjectMapper mapper;




}
