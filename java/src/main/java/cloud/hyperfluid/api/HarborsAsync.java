// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataDockExternalResponseData;
import cloud.hyperfluid.models.EnableSqlEngineRequest;
import cloud.hyperfluid.models.EnableSqlEngineResponse;
import cloud.hyperfluid.models.EnvironmentDirectoryEntry;
import cloud.hyperfluid.models.EnvironmentGovernance;
import cloud.hyperfluid.models.Harbor;
import cloud.hyperfluid.models.HarborNetworkIsolationResponse;
import cloud.hyperfluid.models.SetHarborNetworkIsolationRequest;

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

    private final HarborsCrdAsync crd;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HarborsAsync(Harbors sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.crd = new HarborsCrdAsync(sync.crd());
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
     * The {@code crd} operations.
     *
     * @return the operations
     */
    public HarborsCrdAsync crd() {
        return crd;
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
     * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<EnvironmentDirectoryEntry>> listOrganizationEnvironmentsDirectory(
            final UUID organizationId) {
        return listOrganizationEnvironmentsDirectory(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EnvironmentDirectoryEntry>> listOrganizationEnvironmentsDirectory(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationEnvironmentsDirectory(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Harbor>> list(final UUID organizationId) {
        return list(organizationId, HarborsListOptions.none(), RequestOptions.none());
    }

    /**
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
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
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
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
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentGovernance> retrieveGovernance(
            final UUID organizationId, final UUID harborId) {
        return retrieveGovernance(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentGovernance> retrieveGovernance(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveGovernance(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param environmentGovernance the request body
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentGovernance> updateGovernance(
            final UUID organizationId,
            final UUID harborId,
            final EnvironmentGovernance environmentGovernance) {
        return updateGovernance(
                organizationId, harborId, environmentGovernance, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param environmentGovernance the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentGovernance> updateGovernance(
            final UUID organizationId,
            final UUID harborId,
            final EnvironmentGovernance environmentGovernance,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateGovernance(
                        organizationId, harborId, environmentGovernance, requestOptions)
                .sendAsync();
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

    /**
     * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
     *
     * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders the
     * network policies of the harbor's workloads on its next reconcile.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborNetworkIsolationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HarborNetworkIsolationResponse> updateNetworkIsolation(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest) {
        return updateNetworkIsolation(
                organizationId, harborId, setHarborNetworkIsolationRequest, RequestOptions.none());
    }

    /**
     * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
     *
     * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders the
     * network policies of the harbor's workloads on its next reconcile.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborNetworkIsolationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HarborNetworkIsolationResponse> updateNetworkIsolation(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateNetworkIsolation(
                        organizationId, harborId, setHarborNetworkIsolationRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code crd} operations.
         *
         * @return the operations
         */
        public HarborsCrdAsync.WithRawResponse crd() {
            return HarborsAsync.this.crd.withRawResponse();
        }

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
         * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EnvironmentDirectoryEntry>>>
                listOrganizationEnvironmentsDirectory(final UUID organizationId) {
            return listOrganizationEnvironmentsDirectory(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EnvironmentDirectoryEntry>>>
                listOrganizationEnvironmentsDirectory(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationEnvironmentsDirectory(
                            organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Harbor>>> list(final UUID organizationId) {
            return list(organizationId, HarborsListOptions.none(), RequestOptions.none());
        }

        /**
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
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
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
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
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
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
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentGovernance>> retrieveGovernance(
                final UUID organizationId, final UUID harborId) {
            return retrieveGovernance(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentGovernance>> retrieveGovernance(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveGovernance(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param environmentGovernance the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentGovernance>> updateGovernance(
                final UUID organizationId,
                final UUID harborId,
                final EnvironmentGovernance environmentGovernance) {
            return updateGovernance(
                    organizationId, harborId, environmentGovernance, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param environmentGovernance the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentGovernance>> updateGovernance(
                final UUID organizationId,
                final UUID harborId,
                final EnvironmentGovernance environmentGovernance,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateGovernance(
                            organizationId, harborId, environmentGovernance, requestOptions)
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

        /**
         * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
         *
         * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders
         * the network policies of the harbor's workloads on its next reconcile.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborNetworkIsolationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborNetworkIsolationResponse>>
                updateNetworkIsolation(
                        final UUID organizationId,
                        final UUID harborId,
                        final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest) {
            return updateNetworkIsolation(
                    organizationId,
                    harborId,
                    setHarborNetworkIsolationRequest,
                    RequestOptions.none());
        }

        /**
         * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
         *
         * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders
         * the network policies of the harbor's workloads on its next reconcile.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborNetworkIsolationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborNetworkIsolationResponse>>
                updateNetworkIsolation(
                        final UUID organizationId,
                        final UUID harborId,
                        final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateNetworkIsolation(
                            organizationId,
                            harborId,
                            setHarborNetworkIsolationRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
