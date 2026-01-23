package co.com.nexus.api.shared.mapper;

import co.com.nexus.model.shared.pagination.QueryParams;
import org.springframework.web.reactive.function.server.ServerRequest;

import javax.swing.*;

public final class QueryParamsMapper {
    private QueryParamsMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static QueryParams mapToQueryParams(ServerRequest request) {
        return QueryParams.builder()
                .page(request.queryParam("page").map(Integer::parseInt).orElse(0))
                .size(request.queryParam("size").map(Integer::parseInt).orElse(10))
                .searchKey(request.queryParam("search").orElse(""))
                .sortOrder(request.queryParam("sortOrder").filter(order -> order.equalsIgnoreCase("desc")).map(order -> SortOrder.DESCENDING).orElse(SortOrder.ASCENDING))
                .sortField(request.queryParam("sortField").orElse(""))
                .build();

    }
}
