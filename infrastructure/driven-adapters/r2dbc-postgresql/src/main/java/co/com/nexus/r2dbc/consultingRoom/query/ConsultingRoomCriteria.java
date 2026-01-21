package co.com.nexus.r2dbc.consultingRoom.query;

import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.helper.BaseR2DBCCriteria;
import org.springframework.data.domain.Sort;
import org.springframework.data.relational.core.query.Criteria;

import javax.swing.*;
import java.util.UUID;

public final class ConsultingRoomCriteria extends BaseR2DBCCriteria {
    private final QueryParams queryParams;
    private final UUID id;

    public ConsultingRoomCriteria(UUID id, QueryParams queryParams) {
        super(queryParams);
        this.id = id;
        this.queryParams = queryParams;

    }

    @Override
    public void addFilters() {
        criteria = criteria.and(
                Criteria.where("branch_id").is(id)
        );
    }

    @Override
    protected Sort buildSort() {
        Sort.Direction direction = queryParams.getSortOrder() == SortOrder.ASCENDING
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        if (!queryParams.getSortField().isEmpty()) {
            return Sort.by(Sort.Order.by(queryParams.getSortField()).with(direction));
        }
        return Sort.by(
                Sort.Order.by("floor").with(direction),
                Sort.Order.by("number").with(direction)
        );
    }


}
