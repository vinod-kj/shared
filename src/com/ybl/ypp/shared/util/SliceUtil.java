package com.ybl.ypp.shared.util;

import org.springframework.data.domain.Slice;
import org.springframework.http.HttpHeaders;
import org.springframework.web.util.UriComponentsBuilder;

import java.text.MessageFormat;

public final class SliceUtil {
    private static final String HEADER_X_PREV_PAGE = "X-Prev-Page";
    private static final String HEADER_X_NEXT_PAGE = "X-Next-Page";
    private static final String HEADER_LINK_FORMAT = "<{0}>; rel=\"{1}\"";

    /**
     * Generate pagination headers for a Spring Data {@link org.springframework.data.domain.Page} object.
     *
     * @param uriBuilder The URI builder.
     * @param slice The page.
     * @param <T> The type of slice.
     * @return http header.
     */
    public static <T> HttpHeaders generateSliceHttpHeaders(UriComponentsBuilder uriBuilder, Slice<T> slice) {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HEADER_X_PREV_PAGE, String.valueOf(slice.hasPrevious()));
        headers.add(HEADER_X_NEXT_PAGE, String.valueOf(slice.hasNext()));
        return headers;
    }

    private static String prepareLink(UriComponentsBuilder uriBuilder, int pageNumber, int pageSize, String relType) {
        return MessageFormat.format(HEADER_LINK_FORMAT, preparePageUri(uriBuilder, pageNumber, pageSize), relType);
    }

    private static String preparePageUri(UriComponentsBuilder uriBuilder, int pageNumber, int pageSize) {
        return uriBuilder.replaceQueryParam("page", Integer.toString(pageNumber))
                .replaceQueryParam("size", Integer.toString(pageSize))
                .toUriString()
                .replace(",", "%2C")
                .replace(";", "%3B");
    }
}
