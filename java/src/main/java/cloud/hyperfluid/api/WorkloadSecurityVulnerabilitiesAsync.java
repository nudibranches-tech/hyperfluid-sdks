// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.VulnerabilityExport;
import cloud.hyperfluid.models.VulnerabilityExportRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workload_security.vulnerabilities} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkloadSecurityVulnerabilitiesAsync {
    private final WorkloadSecurityVulnerabilities sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkloadSecurityVulnerabilitiesAsync(WorkloadSecurityVulnerabilities sync) {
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
     * Every vulnerability found in one environment's workloads.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportHarborVulnerabilities(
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportHarborVulnerabilities(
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportHarborVulnerabilities(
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportHarborVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeExportHarborVulnerabilities(
                        organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * The vulnerabilities of the named workloads of one environment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param vulnerabilityExportRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportSelectedVulnerabilities(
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportSelectedVulnerabilities(
            final UUID organizationId,
            final UUID harborId,
            final VulnerabilityExportRequest vulnerabilityExportRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeExportSelectedVulnerabilities(
                        organizationId, harborId, vulnerabilityExportRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Every vulnerability found in the organization's workloads, one entry per CVE, package and
     * installed version, with the workloads it affects. Images without a usable scan are named in
     * the file.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportOrgVulnerabilities(
            final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportOrgVulnerabilities(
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportOrgVulnerabilities(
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
     * @return the response body, once received
     */
    public CompletableFuture<VulnerabilityExport> exportOrgVulnerabilities(
            final UUID organizationId,
            final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeExportOrgVulnerabilities(organizationId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Every vulnerability found in one environment's workloads.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportHarborVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportHarborVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportHarborVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportHarborVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeExportHarborVulnerabilities(
                            organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The vulnerabilities of the named workloads of one environment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param vulnerabilityExportRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportSelectedVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportSelectedVulnerabilities(
                final UUID organizationId,
                final UUID harborId,
                final VulnerabilityExportRequest vulnerabilityExportRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeExportSelectedVulnerabilities(
                            organizationId, harborId, vulnerabilityExportRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Every vulnerability found in the organization's workloads, one entry per CVE, package and
         * installed version, with the workloads it affects. Images without a usable scan are named
         * in the file.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportOrgVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportOrgVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportOrgVulnerabilities(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VulnerabilityExport>> exportOrgVulnerabilities(
                final UUID organizationId,
                final WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeExportOrgVulnerabilities(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
