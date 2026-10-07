// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateHarborCrdRequestBody;
import cloud.hyperfluid.models.DataDockExternalResponseData;
import cloud.hyperfluid.models.EnableSqlEngineRequest;
import cloud.hyperfluid.models.EnableSqlEngineResponse;
import cloud.hyperfluid.models.Harbor;
import cloud.hyperfluid.models.HarborNetworkIsolationResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code harbors} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HarborsAsync {
    private final Harbors sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HarborsAsync(Harbors sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDockExternalResponseData>> listDataDocks(
            final UUID harborId) {
        return listDataDocks(harborId, HarborsListDataDocksOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDockExternalResponseData>> listDataDocks(
            final UUID harborId, final HarborsListDataDocksOptions options) {
        return listDataDocks(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDockExternalResponseData>> listDataDocks(
            final UUID harborId, final RequestOptions requestOptions) {
        return listDataDocks(harborId, HarborsListDataDocksOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DataDockExternalResponseData>> listDataDocks(
            final UUID harborId,
            final HarborsListDataDocksOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataDocks(harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param enableSqlEngineRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EnableSqlEngineResponse> enableSqlEngine(
            final UUID harborId, final EnableSqlEngineRequest enableSqlEngineRequest) {
        return enableSqlEngine(harborId, enableSqlEngineRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param enableSqlEngineRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnableSqlEngineResponse> enableSqlEngine(
            final UUID harborId,
            final EnableSqlEngineRequest enableSqlEngineRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeEnableSqlEngine(harborId, enableSqlEngineRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Harbor>> list(final UUID organizationId) {
        return list(organizationId, HarborsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<Harbor>> list(
            final UUID organizationId, final HarborsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Harbor>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, HarborsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Harbor>> list(
            final UUID organizationId,
            final HarborsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createHarborCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Harbor> createCrd(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody) {
        return createCrd(organizationId, createHarborCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createHarborCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Harbor> createCrd(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(organizationId, createHarborCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final String harborSlug) {
        return deleteCrd(organizationId, harborSlug, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId,
            final String harborSlug,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, harborSlug, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HarborNetworkIsolationResponse> retrieveNetworkIsolation(
            final UUID organizationId, final UUID harborId) {
        return retrieveNetworkIsolation(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HarborNetworkIsolationResponse> retrieveNetworkIsolation(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveNetworkIsolation(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDockExternalResponseData>>> listDataDocks(
                final UUID harborId) {
            return listDataDocks(
                    harborId, HarborsListDataDocksOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDockExternalResponseData>>> listDataDocks(
                final UUID harborId, final HarborsListDataDocksOptions options) {
            return listDataDocks(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDockExternalResponseData>>> listDataDocks(
                final UUID harborId, final RequestOptions requestOptions) {
            return listDataDocks(harborId, HarborsListDataDocksOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DataDockExternalResponseData>>> listDataDocks(
                final UUID harborId,
                final HarborsListDataDocksOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDataDocks(harborId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param enableSqlEngineRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnableSqlEngineResponse>> enableSqlEngine(
                final UUID harborId, final EnableSqlEngineRequest enableSqlEngineRequest) {
            return enableSqlEngine(harborId, enableSqlEngineRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param enableSqlEngineRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnableSqlEngineResponse>> enableSqlEngine(
                final UUID harborId,
                final EnableSqlEngineRequest enableSqlEngineRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeEnableSqlEngine(harborId, enableSqlEngineRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Harbor>>> list(final UUID organizationId) {
            return list(organizationId, HarborsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Harbor>>> list(
                final UUID organizationId, final HarborsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Harbor>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, HarborsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Harbor>>> list(
                final UUID organizationId,
                final HarborsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createHarborCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Harbor>> createCrd(
                final UUID organizationId,
                final CreateHarborCrdRequestBody createHarborCrdRequestBody) {
            return createCrd(organizationId, createHarborCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createHarborCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Harbor>> createCrd(
                final UUID organizationId,
                final CreateHarborCrdRequestBody createHarborCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId, createHarborCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final String harborSlug) {
            return deleteCrd(organizationId, harborSlug, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final String harborSlug,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, harborSlug, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborNetworkIsolationResponse>>
                retrieveNetworkIsolation(final UUID organizationId, final UUID harborId) {
            return retrieveNetworkIsolation(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborNetworkIsolationResponse>>
                retrieveNetworkIsolation(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveNetworkIsolation(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }
    }
}
