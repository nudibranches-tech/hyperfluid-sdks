// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataDock;
import cloud.hyperfluid.models.RefreshDataDocksResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code orgs} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class OrgsAsync {
    private final Orgs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgsAsync(Orgs sync) {
        this.sync = sync;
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
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> listDataDocks(final UUID organizationId) {
        return listDataDocks(
                organizationId, OrgsListDataDocksOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> listDataDocks(
            final UUID organizationId, final OrgsListDataDocksOptions options) {
        return listDataDocks(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> listDataDocks(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listDataDocks(organizationId, OrgsListDataDocksOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> listDataDocks(
            final UUID organizationId,
            final OrgsListDataDocksOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataDocks(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RefreshDataDocksResponse> refreshDataDocks(final UUID organizationId) {
        return refreshDataDocks(organizationId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RefreshDataDocksResponse> refreshDataDocks(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRefreshDataDocks(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> listDataDocks(
                final UUID organizationId) {
            return listDataDocks(
                    organizationId, OrgsListDataDocksOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> listDataDocks(
                final UUID organizationId, final OrgsListDataDocksOptions options) {
            return listDataDocks(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> listDataDocks(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listDataDocks(organizationId, OrgsListDataDocksOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> listDataDocks(
                final UUID organizationId,
                final OrgsListDataDocksOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDataDocks(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshDataDocksResponse>> refreshDataDocks(
                final UUID organizationId) {
            return refreshDataDocks(organizationId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshDataDocksResponse>> refreshDataDocks(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRefreshDataDocks(organizationId, requestOptions).sendRawAsync();
        }
    }
}
