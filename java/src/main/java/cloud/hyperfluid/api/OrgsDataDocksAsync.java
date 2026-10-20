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
 * The {@code orgs.data_docks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrgsDataDocksAsync {
    private final OrgsDataDocks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgsDataDocksAsync(OrgsDataDocks sync) {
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
    public CompletableFuture<List<DataDock>> list(final UUID organizationId) {
        return list(organizationId, OrgsDataDocksListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> list(
            final UUID organizationId, final OrgsDataDocksListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, OrgsDataDocksListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDock>> list(
            final UUID organizationId,
            final OrgsDataDocksListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RefreshDataDocksResponse> refresh(final UUID organizationId) {
        return refresh(organizationId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RefreshDataDocksResponse> refresh(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRefresh(organizationId, requestOptions).sendAsync();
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
        public CompletableFuture<ApiResponse<List<DataDock>>> list(final UUID organizationId) {
            return list(organizationId, OrgsDataDocksListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> list(
                final UUID organizationId, final OrgsDataDocksListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, OrgsDataDocksListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDock>>> list(
                final UUID organizationId,
                final OrgsDataDocksListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshDataDocksResponse>> refresh(
                final UUID organizationId) {
            return refresh(organizationId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshDataDocksResponse>> refresh(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRefresh(organizationId, requestOptions).sendRawAsync();
        }
    }
}
