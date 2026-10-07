// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.UnifiedCatalogResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code unified_catalog} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class UnifiedCatalog {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UnifiedCatalog(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @return the response body
     */
    public UnifiedCatalogResponse retrieve() {
        return retrieve(UnifiedCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @param options the optional parameters
     * @return the response body
     */
    public UnifiedCatalogResponse retrieve(final UnifiedCatalogRetrieveOptions options) {
        return retrieve(options, RequestOptions.none());
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UnifiedCatalogResponse retrieve(final RequestOptions requestOptions) {
        return retrieve(UnifiedCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * Get unified catalog of all tables from Trino DataDocks
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UnifiedCatalogResponse retrieve(
            final UnifiedCatalogRetrieveOptions options, final RequestOptions requestOptions) {
        return exchangeRetrieve(options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<UnifiedCatalogResponse> exchangeRetrieve(
            final UnifiedCatalogRetrieveOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v1/unified-catalog");
        UUID value1 = options.harborId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("harbor_id", Utils.serializeQueryParam(value1));
        }
        return client.withSecurity(List.of(List.of("api_key")))
                .call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(UnifiedCatalogResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @return the status, headers and body
         */
        public ApiResponse<UnifiedCatalogResponse> retrieve() {
            return retrieve(UnifiedCatalogRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<UnifiedCatalogResponse> retrieve(
                final UnifiedCatalogRetrieveOptions options) {
            return retrieve(options, RequestOptions.none());
        }

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UnifiedCatalogResponse> retrieve(final RequestOptions requestOptions) {
            return retrieve(UnifiedCatalogRetrieveOptions.none(), requestOptions);
        }

        /**
         * Get unified catalog of all tables from Trino DataDocks
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UnifiedCatalogResponse> retrieve(
                final UnifiedCatalogRetrieveOptions options, final RequestOptions requestOptions) {
            return UnifiedCatalog.this.exchangeRetrieve(options, requestOptions).sendRaw();
        }
    }
}
