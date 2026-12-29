// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.VulnerabilityExport;
import cloud.hyperfluid.models.VulnerabilityExportFormat;
import cloud.hyperfluid.models.VulnerabilityExportRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code workload_security.vulnerabilities} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class WorkloadSecurityVulnerabilities {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WorkloadSecurityVulnerabilities(HyperfluidHttpClient client) {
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
     * Every vulnerability found in one environment's workloads.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public VulnerabilityExport exportHarborVulnerabilities(
            final UUID organizationId, final UUID harborId) {
        return exportHarborVulnerabilities(
                organizationId,
                harborId,
                WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Every vulnerability found in one environment's workloads.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public VulnerabilityExport exportHarborVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options) {
        return exportHarborVulnerabilities(
                organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * Every vulnerability found in one environment's workloads.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VulnerabilityExport exportHarborVulnerabilities(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exportHarborVulnerabilities(
                organizationId,
                harborId,
                WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions.none(),
                requestOptions);
    }

    /**
     * Every vulnerability found in one environment's workloads.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VulnerabilityExport exportHarborVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options,
            final RequestOptions requestOptions) {
        return exchangeExportHarborVulnerabilities(
                        organizationId, harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VulnerabilityExport> exchangeExportHarborVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options,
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
                        .addPathSegments("workload-security/vulnerabilities/export");
        VulnerabilityExportFormat value1 = options.format().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("format", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "429",
                        "500")
                .options(requestOptions)
                .returning(VulnerabilityExport.class);
    }

    /**
     * The vulnerabilities of the named workloads of one environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param vulnerabilityExportRequest the request body
     * @return the response body
     */
    public VulnerabilityExport exportSelectedVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final VulnerabilityExportRequest vulnerabilityExportRequest) {
        return exportSelectedVulnerabilities(
                organizationId, harborId, vulnerabilityExportRequest, RequestOptions.none());
    }

    /**
     * The vulnerabilities of the named workloads of one environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param vulnerabilityExportRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VulnerabilityExport exportSelectedVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final VulnerabilityExportRequest vulnerabilityExportRequest,
            final RequestOptions requestOptions) {
        return exchangeExportSelectedVulnerabilities(
                        organizationId, harborId, vulnerabilityExportRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VulnerabilityExport> exchangeExportSelectedVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final VulnerabilityExportRequest vulnerabilityExportRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(vulnerabilityExportRequest, "body");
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
                        .addPathSegments("workload-security/vulnerabilities/export")
                        .build();
        return client.call("POST", url)
                .json(vulnerabilityExportRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "429",
                        "500")
                .options(requestOptions)
                .returning(VulnerabilityExport.class);
    }

    /**
     * Every vulnerability found in the organization's workloads, one entry per CVE, package and
     * installed version, with the workloads it affects. Images without a usable scan are named in
     * the file.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public VulnerabilityExport exportOrgVulnerabilities(final UUID organizationId) {
        return exportOrgVulnerabilities(
                organizationId,
                WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Every vulnerability found in the organization's workloads, one entry per CVE, package and
     * installed version, with the workloads it affects. Images without a usable scan are named in
     * the file.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public VulnerabilityExport exportOrgVulnerabilities(
            final UUID organizationId,
            final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options) {
        return exportOrgVulnerabilities(organizationId, options, RequestOptions.none());
    }

    /**
     * Every vulnerability found in the organization's workloads, one entry per CVE, package and
     * installed version, with the workloads it affects. Images without a usable scan are named in
     * the file.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VulnerabilityExport exportOrgVulnerabilities(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exportOrgVulnerabilities(
                organizationId,
                WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions.none(),
                requestOptions);
    }

    /**
     * Every vulnerability found in the organization's workloads, one entry per CVE, package and
     * installed version, with the workloads it affects. Images without a usable scan are named in
     * the file.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VulnerabilityExport exportOrgVulnerabilities(
            final UUID organizationId,
            final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options,
            final RequestOptions requestOptions) {
        return exchangeExportOrgVulnerabilities(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VulnerabilityExport> exchangeExportOrgVulnerabilities(
            final UUID organizationId,
            final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("workload-security/vulnerabilities/export");
        VulnerabilityExportFormat value1 = options.format().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("format", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "429", "500")
                .options(requestOptions)
                .returning(VulnerabilityExport.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Every vulnerability found in one environment's workloads.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportHarborVulnerabilities(
                final UUID organizationId, final UUID harborId) {
            return exportHarborVulnerabilities(
                    organizationId,
                    harborId,
                    WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Every vulnerability found in one environment's workloads.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportHarborVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options) {
            return exportHarborVulnerabilities(
                    organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * Every vulnerability found in one environment's workloads.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportHarborVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return exportHarborVulnerabilities(
                    organizationId,
                    harborId,
                    WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions.none(),
                    requestOptions);
        }

        /**
         * Every vulnerability found in one environment's workloads.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportHarborVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options,
                final RequestOptions requestOptions) {
            return WorkloadSecurityVulnerabilities.this
                    .exchangeExportHarborVulnerabilities(
                            organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The vulnerabilities of the named workloads of one environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param vulnerabilityExportRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportSelectedVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final VulnerabilityExportRequest vulnerabilityExportRequest) {
            return exportSelectedVulnerabilities(
                    organizationId, harborId, vulnerabilityExportRequest, RequestOptions.none());
        }

        /**
         * The vulnerabilities of the named workloads of one environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param vulnerabilityExportRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportSelectedVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final VulnerabilityExportRequest vulnerabilityExportRequest,
                final RequestOptions requestOptions) {
            return WorkloadSecurityVulnerabilities.this
                    .exchangeExportSelectedVulnerabilities(
                            organizationId, harborId, vulnerabilityExportRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Every vulnerability found in the organization's workloads, one entry per CVE, package and
         * installed version, with the workloads it affects. Images without a usable scan are named
         * in the file.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportOrgVulnerabilities(
                final UUID organizationId) {
            return exportOrgVulnerabilities(
                    organizationId,
                    WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Every vulnerability found in the organization's workloads, one entry per CVE, package and
         * installed version, with the workloads it affects. Images without a usable scan are named
         * in the file.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportOrgVulnerabilities(
                final UUID organizationId,
                final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options) {
            return exportOrgVulnerabilities(organizationId, options, RequestOptions.none());
        }

        /**
         * Every vulnerability found in the organization's workloads, one entry per CVE, package and
         * installed version, with the workloads it affects. Images without a usable scan are named
         * in the file.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportOrgVulnerabilities(
                final UUID organizationId, final RequestOptions requestOptions) {
            return exportOrgVulnerabilities(
                    organizationId,
                    WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions.none(),
                    requestOptions);
        }

        /**
         * Every vulnerability found in the organization's workloads, one entry per CVE, package and
         * installed version, with the workloads it affects. Images without a usable scan are named
         * in the file.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VulnerabilityExport> exportOrgVulnerabilities(
                final UUID organizationId,
                final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options,
                final RequestOptions requestOptions) {
            return WorkloadSecurityVulnerabilities.this
                    .exchangeExportOrgVulnerabilities(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
