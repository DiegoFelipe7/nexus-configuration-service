package co.com.nexus.r2dbc.shared;

import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.helper.BaseR2DBCCriteria;

public class BaseCriteria extends BaseR2DBCCriteria {
    public BaseCriteria(QueryParams queryParams) {
        super(queryParams);
        this.addFilters();
        this.applyGlobalFilters();
    }

    @Override
    public void addFilters() {
        // Implement any specific filters for the base criteria if needed
        // For now, it just initializes the criteria without additional filters
        build();
    }


}
