// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ImageScanDetail;
import cloud.hyperfluid.models.MapBadge;
import cloud.hyperfluid.models.ObservedFlows;
import cloud.hyperfluid.models.OrgRescanRequestBody;
import cloud.hyperfluid.models.OrganizationWorkloadView;
import cloud.hyperfluid.models.RescanResponse;
import cloud.hyperfluid.models.RestartRow;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code workload_security} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class WorkloadSecurity {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final WorkloadSecurityCvePolicies cvePolicies;

    private final WorkloadSecuritySettings settings;

    private final WorkloadSecurityVulnerabilities vulnerabilities;

    private final WorkloadSecurityWorkloads workloads;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkloadSecurity(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.cvePolicies = new WorkloadSecurityCvePolicies(client);

        this.settings = new WorkloadSecuritySettings(client);

        this.vulnerabilities = new WorkloadSecurityVulnerabilities(client);

        this.workloads = new WorkloadSecurityWorkloads(client);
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
    public WorkloadSecurityCvePolicies cvePolicies() {
        return cvePolicies;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public WorkloadSecuritySettings settings() {
        return settings;
    }

    /**
     * The {@code vulnerabilities} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityVulnerabilities vulnerabilities() {
        return vulnerabilities;
    }

    /**
     * The {@code workloads} operations.
     *
     * @return the operations
     */
    public WorkloadSecurityWorkloads workloads() {
        return workloads;
    }

    /**
     * The network flows observed for all the environment's workloads together. <code>
     * available: false</code> when the flow metrics cannot be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public ObservedFlows listFlows(final UUID organizationId, final UUID harborId) {
        return listFlows(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The network flows observed for all the environment's workloads together. <code>
     * available: false</code> when the flow metrics cannot be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ObservedFlows listFlows(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListFlows(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ObservedFlows> exchangeListFlows(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/flows")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ObservedFlows.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<MapBadge> listMapBadges(final UUID organizationId, final UUID harborId) {
        return listMapBadges(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<MapBadge> listMapBadges(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListMapBadges(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<MapBadge>> exchangeListMapBadges(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/map-badges")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<MapBadge>>() {});
    }

    /**
     * The restarts of the environment's workloads: their total, the last termination, and the count
     * over the last hour and the last 24 hours. A window is null when its metrics cannot be read.
     * <code>?window=1h</code> or <code>?window=24h</code> computes only that window and leaves the
     * other null.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RestartRow> listRestarts(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(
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
     * @return the response body
     */
    public List<RestartRow> listRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListRestarts(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RestartRow>> exchangeListRestarts(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityListRestartsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("workload-security/restarts");
        String value1 = options.window().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("window", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<RestartRow>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @return the response body
     */
    public ImageScanDetail retrieveImage(final UUID organizationId, final String digest) {
        return retrieveImage(organizationId, digest, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digest the {@code digest} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ImageScanDetail retrieveImage(
            final UUID organizationId, final String digest, final RequestOptions requestOptions) {
        return exchangeRetrieveImage(organizationId, digest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ImageScanDetail> exchangeRetrieveImage(
            final UUID organizationId, final String digest, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(digest, "digest");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/images")
                        .addPathSegment(Utils.pathSegment("digest", digest))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ImageScanDetail.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrganizationWorkloadView retrieveOverview(final UUID organizationId) {
        return retrieveOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationWorkloadView retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOverview(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrganizationWorkloadView> exchangeRetrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/overview")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrganizationWorkloadView.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @return the response body
     */
    public RescanResponse rescan(
            final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
        return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param orgRescanRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RescanResponse rescan(
            final UUID organizationId,
            final OrgRescanRequestBody orgRescanRequestBody,
            final RequestOptions requestOptions) {
        return exchangeRescan(organizationId, orgRescanRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RescanResponse> exchangeRescan(
            final UUID organizationId,
            final OrgRescanRequestBody orgRescanRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(orgRescanRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("workload-security/rescan")
                        .build();
        return client.call("POST", url)
                .json(orgRescanRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "429", "500")
                .options(requestOptions)
                .returning(RescanResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code cve_policies} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityCvePolicies.WithRawResponse cvePolicies() {
            return WorkloadSecurity.this.cvePolicies.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public WorkloadSecuritySettings.WithRawResponse settings() {
            return WorkloadSecurity.this.settings.withRawResponse();
        }

        /**
         * The {@code vulnerabilities} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityVulnerabilities.WithRawResponse vulnerabilities() {
            return WorkloadSecurity.this.vulnerabilities.withRawResponse();
        }

        /**
         * The {@code workloads} operations.
         *
         * @return the operations
         */
        public WorkloadSecurityWorkloads.WithRawResponse workloads() {
            return WorkloadSecurity.this.workloads.withRawResponse();
        }

        /**
         * The network flows observed for all the environment's workloads together. <code>
         * available: false</code> when the flow metrics cannot be read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ObservedFlows> listFlows(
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
         * @return the status, headers and body
         */
        public ApiResponse<ObservedFlows> listFlows(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListFlows(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<MapBadge>> listMapBadges(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<MapBadge>> listMapBadges(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListMapBadges(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * The restarts of the environment's workloads: their total, the last termination, and the
         * count over the last hour and the last 24 hours. A window is null when its metrics cannot
         * be read. <code>?window=1h</code> or <code>?window=24h</code> computes only that window
         * and leaves the other null.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RestartRow>> listRestarts(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityListRestartsOptions options,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeListRestarts(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ImageScanDetail> retrieveImage(
                final UUID organizationId, final String digest) {
            return retrieveImage(organizationId, digest, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digest the {@code digest} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ImageScanDetail> retrieveImage(
                final UUID organizationId,
                final String digest,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRetrieveImage(organizationId, digest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationWorkloadView> retrieveOverview(final UUID organizationId) {
            return retrieveOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationWorkloadView> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRetrieveOverview(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<RescanResponse> rescan(
                final UUID organizationId, final OrgRescanRequestBody orgRescanRequestBody) {
            return rescan(organizationId, orgRescanRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/workload-security/rescan}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param orgRescanRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RescanResponse> rescan(
                final UUID organizationId,
                final OrgRescanRequestBody orgRescanRequestBody,
                final RequestOptions requestOptions) {
            return WorkloadSecurity.this
                    .exchangeRescan(organizationId, orgRescanRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
