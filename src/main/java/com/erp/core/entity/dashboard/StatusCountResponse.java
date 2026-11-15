package com.erp.core.entity.dashboard;

/** Count of entities grouped by a status value, with an optional summed amount. */
public record StatusCountResponse(
        String status,
        long count,
        Double amount
) {

	/** Convenience constructor when no amount is to be reported. */
	public StatusCountResponse(String status, long count) {
		this(status, count, null);
	}
}
