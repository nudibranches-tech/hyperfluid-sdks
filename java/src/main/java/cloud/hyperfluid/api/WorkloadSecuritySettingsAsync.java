// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgWorkloadScanSettingsResponse;
import cloud.hyperfluid.models.SetOrgSettingsBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code workload_security.settings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WorkloadSecuritySettingsAsync {
    private final WorkloadSecuritySettings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WorkloadSecuritySettingsAsync(WorkloadSecuritySettings sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> update(
            final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
        return update(organizationId, setOrgSettingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrgSettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgWorkloadScanSettingsResponse> update(
            final UUID organizationId,
            final SetOrgSettingsBody setOrgSettingsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, setOrgSettingsBody, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> update(
                final UUID organizationId, final SetOrgSettingsBody setOrgSettingsBody) {
            return update(organizationId, setOrgSettingsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/workload-security/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrgSettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgWorkloadScanSettingsResponse>> update(
                final UUID organizationId,
                final SetOrgSettingsBody setOrgSettingsBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, setOrgSettingsBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
