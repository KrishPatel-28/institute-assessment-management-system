package com.practice.responseHandler;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Builds the common response envelope: status, message, data and (for paged
 * results) the paging fields.
 */
public class GenericResponseHandlers {

    private static final String DATA_CONST = "data";
    private static final String STATUS_CODE_CONST = "status";
    private static final String MESSAGE_CONST = "message";
    private static final String PAGE_NUMBER = "pageNumber";
    private static final String TOTAL_PAGES = "totalPages";
    private static final String HAS_PREVIOUS_PAGE = "hasPreviousPage";
    private static final String HAS_NEXT_PAGE = "hasNextPage";
    private static final String TOTAL_COUNT = "totalCount";
    private static final String PAGE_SIZE = "pageSize";

    private GenericResponseHandlers() {
    }

    public static class Builder {
	private Object data;
	private HttpStatus status = HttpStatus.OK;
	private String message;
	// boxed so that page 0 is reported instead of being treated as "not set"
	private Integer pageNumber;
	private Integer totalPages;
	private Boolean hasPreviousPage;
	private Boolean hasNextPage;
	private Long totalCount;
	private Long pageSize;

	public Builder setData(final Object data) {
	    this.data = data;
	    return this;
	}

	public Builder setStatus(final HttpStatus status) {
	    this.status = status;
	    return this;
	}

	public Builder setMessage(final String message) {
	    this.message = message;
	    return this;
	}

	public Builder setPageNumber(final int pageNumber) {
	    this.pageNumber = pageNumber;
	    return this;
	}

	public Builder setTotalPages(final int totalPages) {
	    this.totalPages = totalPages;
	    return this;
	}

	public Builder setHasPreviousPage(final boolean hasPreviousPage) {
	    this.hasPreviousPage = hasPreviousPage;
	    return this;
	}

	public Builder setHasNextPage(final boolean hasNextPage) {
	    this.hasNextPage = hasNextPage;
	    return this;
	}

	public Builder setTotalCount(final Long totalCount) {
	    this.totalCount = totalCount;
	    return this;
	}

	public Builder setPageSize(final Long pageSize) {
	    this.pageSize = pageSize;
	    return this;
	}

	/**
	 * Fills data and every paging field from a Spring Data page.
	 */
	public Builder setPage(final Page<?> page) {
	    this.data = page.getContent();
	    this.pageNumber = page.getNumber();
	    this.pageSize = (long) page.getSize();
	    this.totalPages = page.getTotalPages();
	    this.totalCount = page.getTotalElements();
	    this.hasPreviousPage = page.hasPrevious();
	    this.hasNextPage = page.hasNext();
	    return this;
	}

	public ResponseEntity<Object> create() {
	    final Map<String, Object> responseMap = new LinkedHashMap<>(10);
	    responseMap.put(STATUS_CODE_CONST, status.value());
	    responseMap.put(MESSAGE_CONST, message);
	    if (data != null) {
		responseMap.put(DATA_CONST, data);
	    }
	    if (pageNumber != null) {
		responseMap.put(PAGE_NUMBER, pageNumber);
	    }
	    if (pageSize != null) {
		responseMap.put(PAGE_SIZE, pageSize);
	    }
	    if (totalPages != null) {
		responseMap.put(TOTAL_PAGES, totalPages);
	    }
	    if (totalCount != null) {
		responseMap.put(TOTAL_COUNT, totalCount);
	    }
	    if (hasPreviousPage != null) {
		responseMap.put(HAS_PREVIOUS_PAGE, hasPreviousPage);
	    }
	    if (hasNextPage != null) {
		responseMap.put(HAS_NEXT_PAGE, hasNextPage);
	    }
	    return new ResponseEntity<>(responseMap, status);
	}
    }
}
