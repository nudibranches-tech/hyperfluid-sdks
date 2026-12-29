// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ImageScanDetail;
import cloud.hyperfluid.models.MapBadge;
import cloud.hyperfluid.models.ObservedFlows;
import cloud.hyperfluid.models.OrgRescanRequestBody;
import cloud.hyperfluid.models.OrganizationWorkloadView;
import cloud.hyperfluid.models.RescanResponse;
import cloud.hyperfluid.models.RestartRow;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workload_security} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkloadSecurityAsync {
    private final WorkloadSecurity sync;
    private final WithRawResponse withRawResponse;

    private final WorkloadSecurityCvePoliciesAsync cvePolicies;

    private final WorkloadSecuritySettingsAsync settings;

    private final WorkloadSecurityVulnerabilitiesAsync vulnerabilities;

    private final WorkloadSecurityWorkloadsAsync workloads;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkloadSecurityAsync(WorkloadSecurity sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.cvePolicies = new WorkloadSecurityCvePoliciesAsync(sync.cvePolicies());

        this.settings = new WorkloadSecuritySettingsAsync(sync.settings());

        this.vulnerabilities = new WorkloadSecurityVulnerabilitiesAsync(sync.vulnerabilities());

        this.workloads = new WorkloadSecurityWorkloadsAsync(sync.workloads());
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
     * The {@code cve_policies} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityCvePoliciesAsync cvePolicies() {
        return cvePolicies;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public WorkloadSecuritySettingsAsync settings() {
        return settings;
    }

    /**
     * The {@code vulnerabilities} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityVulnerabilitiesAsync vulnerabilities() {
        return vulnerabilities;
    }

    /**
     * The {@code workloads} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityWorkloadsAsync workloads() {
        return workloads;
    }

    /**
     * The network flows observed for all the environment's workloads together. <code>
     * available: false</code> when the flow metrics cannot be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ObservedFlows> listFlows(
            final UUID organizationId, final UUID harborId) {
        return listFlows(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The network flows observed for all the environment's workloads together. <code>
     * available: false</code> when the flow metrics cannot be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObservedFlows> listFlows(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListFlows(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<MapBadge>> listMapBadges(
            final UUID organizationId, final UUID harborId) {
        return listMapBadges(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<MapBadge>> listMapBadges(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListMapBadges(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * The restarts of the environment's workloads: their total, the last termination, and the count
     * over the last hour and the last 24 hours. A window is null when its metrics cannot be read.
     * <code>?window=1h</code> or <code>?window=24h</code> computes only that window and leaves the
     * other null.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId, final UUID harborId) {
        return listRestarts(
                organizationId,
                harborId,
                WorkloadSecurityListRestartsOptions.none(),
                RequestOptions.none());
    }

    /**
     * The restarts of the environment's workloads: their total, the last termination, and the count
     * over the last hour and the last 24 hours. A window is null when its metrics cannot be read.
     * <code>?window=1h</code> or <code>?window=24h</code> computes only that window and leaves the
     * other null.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options) {
        return listRestarts(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The restarts of the environment's workloads: their total, the last termination, and the count
     * over the last hour and the last 24 hours. A window is null when its metrics cannot be read.
     * <code>?window=1h</code> or <code>?window=24h</code> computes only that window and leaves the
     * other null.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return listRestarts(
                organizationId,
                harborId,
                WorkloadSecurityListRestartsOptions.none(),
                requestOptions);
    }

    /**
     * The restarts of the environment's workloads: their total, the last termination, and the count
     * over the last hour and the last 24 hours. A window is null when its metrics cannot be read.
     * <code>?window=1h</code> or <code>?window=24h</code> computes only that window and leaves the
     * other null.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RestartRow>> listRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRestarts(organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ImageScanDetail> retrieveImage(
            final UUID organizationId, final String digest) {
        return retrieveImage(organizationId, digest, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ImageScanDetail> retrieveImage(
            final UUID organizationId, final String digest, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveImage(organizationId, digest, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationWorkloadView> retrieveOverview(final UUID organizationId) {
        return retrieveOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationWorkloadView> retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOverview(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<RescanResponse> rescan(
            final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
        return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RescanResponse> rescan(
            final UUID organizationId,
            final OrgRescanRequestBody orgRescanRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeRescan(organizationId, orgRescanRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code cve_policies} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityCvePoliciesAsync.WithRawResponse cvePolicies() {
            return WorkloadSecurityAsync.this.cvePolicies.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public WorkloadSecuritySettingsAsync.WithRawResponse settings() {
            return WorkloadSecurityAsync.this.settings.withRawResponse();
        }

        /**
         * The {@code vulnerabilities} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityVulnerabilitiesAsync.WithRawResponse vulnerabilities() {
            return WorkloadSecurityAsync.this.vulnerabilities.withRawResponse();
        }

        /**
         * The {@code workloads} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityWorkloadsAsync.WithRawResponse workloads() {
            return WorkloadSecurityAsync.this.workloads.withRawResponse();
        }

        /**
         * The network flows observed for all the environment's workloads together. <code>
         * available: false</code> when the flow metrics cannot be read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObservedFlows>> listFlows(
                final UUID organizationId, final UUID harborId) {
            return listFlows(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The network flows observed for all the environment's workloads together. <code>
         * available: false</code> when the flow metrics cannot be read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObservedFlows>> listFlows(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListFlows(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MapBadge>>> listMapBadges(
                final UUID organizationId, final UUID harborId) {
            return listMapBadges(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MapBadge>>> listMapBadges(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListMapBadges(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The restarts of the environment's workloads: their total, the last termination, and the
         * count over the last hour and the last 24 hours. A window is null when its metrics cannot
         * be read. <code>?window=1h</code> or <code>?window=24h</code> computes only that window
         * and leaves the other null.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId, final UUID harborId) {
            return listRestarts(
                    organizationId,
                    harborId,
                    WorkloadSecurityListRestartsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The restarts of the environment's workloads: their total, the last termination, and the
         * count over the last hour and the last 24 hours. A window is null when its metrics cannot
         * be read. <code>?window=1h</code> or <code>?window=24h</code> computes only that window
         * and leaves the other null.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityListRestartsOptions options) {
            return listRestarts(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The restarts of the environment's workloads: their total, the last termination, and the
         * count over the last hour and the last 24 hours. A window is null when its metrics cannot
         * be read. <code>?window=1h</code> or <code>?window=24h</code> computes only that window
         * and leaves the other null.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return listRestarts(
                    organizationId,
                    harborId,
                    WorkloadSecurityListRestartsOptions.none(),
                    requestOptions);
        }

        /**
         * The restarts of the environment's workloads: their total, the last termination, and the
         * count over the last hour and the last 24 hours. A window is null when its metrics cannot
         * be read. <code>?window=1h</code> or <code>?window=24h</code> computes only that window
         * and leaves the other null.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RestartRow>>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityListRestartsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListRestarts(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScanDetail>> retrieveImage(
                final UUID organizationId, final String digest) {
            return retrieveImage(organizationId, digest, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScanDetail>> retrieveImage(
                final UUID organizationId,
                final String digest,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveImage(organizationId, digest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationWorkloadView>> retrieveOverview(
                final UUID organizationId) {
            return retrieveOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationWorkloadView>> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOverview(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RescanResponse>> rescan(
                final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
            return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RescanResponse>> rescan(
                final UUID organizationId,
                final OrgRescanRequestBody orgRescanRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeRescan(organizationId, orgRescanRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
