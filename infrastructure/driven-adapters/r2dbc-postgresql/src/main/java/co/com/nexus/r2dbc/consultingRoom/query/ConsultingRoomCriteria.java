package co.com.nexus.r2dbc.consultingRoom.query;

import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.helper.BaseR2DBCCriteria;
import org.springframework.data.domain.Sort;

import javax.swing.*;

public final class ConsultingRoomCriteria extends BaseR2DBCCriteria {
    private final QueryParams queryParams;

    public ConsultingRoomCriteria(QueryParams queryParams) {
        super(queryParams);
        this.queryParams = queryParams;
        this.addFilters();
    }

    @Override
    public void addFilters() {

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
