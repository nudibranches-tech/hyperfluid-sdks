// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ServiceAccountAccess;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsAsync {
    private final AccessRequests sync;
    private final WithRawResponse withRawResponse;

    private final AccessRequestsAccessAsync access;

    private final AccessRequestsApprovalRulesAsync approvalRules;

    private final AccessRequestsRequestsAsync requests;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsAsync(AccessRequests sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.access = new AccessRequestsAccessAsync(sync.access());

        this.approvalRules = new AccessRequestsApprovalRulesAsync(sync.approvalRules());

        this.requests = new AccessRequestsRequestsAsync(sync.requests());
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
     * The {@code access} operations.
     *
     * @return the operations
     */
    public AccessRequestsAccessAsync access() {
        return access;
    }

    /**
     * The {@code approval_rules} operations.
     *
     * @return the operations
     */
    public AccessRequestsApprovalRulesAsync approvalRules() {
        return approvalRules;
    }

    /**
     * The {@code requests} operations.
     *
     * @return the operations
     */
    public AccessRequestsRequestsAsync requests() {
        return requests;
    }

    /**
     * The access of a service account and who can act as it.
     *
     * <p>For a holder of <code>grant:read</code>: every line, and the members who hold <code>
     * service_account:manage_credentials</code> or <code>service_account:update</code> on the
     * account. An account of another organization answers 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountAccess> listOrganizationServiceAccountAccess(
            final UUID organizationId, final UUID serviceAccountId) {
        return listOrganizationServiceAccountAccess(
                organizationId, serviceAccountId, RequestOptions.none());
    }

    /**
     * The access of a service account and who can act as it.
     *
     * <p>For a holder of <code>grant:read</code>: every line, and the members who hold <code>
     * service_account:manage_credentials</code> or <code>service_account:update</code> on the
     * account. An account of another organization answers 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountAccess> listOrganizationServiceAccountAccess(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationServiceAccountAccess(
                        organizationId, serviceAccountId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code access} operations.
         *
         * @return the operations
         */
        public AccessRequestsAccessAsync.WithRawResponse access() {
            return AccessRequestsAsync.this.access.withRawResponse();
        }

        /**
         * The {@code approval_rules} operations.
         *
         * @return the operations
         */
        public AccessRequestsApprovalRulesAsync.WithRawResponse approvalRules() {
            return AccessRequestsAsync.this.approvalRules.withRawResponse();
        }

        /**
         * The {@code requests} operations.
         *
         * @return the operations
         */
        public AccessRequestsRequestsAsync.WithRawResponse requests() {
            return AccessRequestsAsync.this.requests.withRawResponse();
        }

        /**
         * The access of a service account and who can act as it.
         *
         * <p>For a holder of <code>grant:read</code>: every line, and the members who hold <code>
         * service_account:manage_credentials</code> or <code>service_account:update</code> on the
         * account. An account of another organization answers 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountAccess>>
                listOrganizationServiceAccountAccess(
                        final UUID organizationId, final UUID serviceAccountId) {
            return listOrganizationServiceAccountAccess(
                    organizationId, serviceAccountId, RequestOptions.none());
        }

        /**
         * The access of a service account and who can act as it.
         *
         * <p>For a holder of <code>grant:read</code>: every line, and the members who hold <code>
         * service_account:manage_credentials</code> or <code>service_account:update</code> on the
         * account. An account of another organization answers 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountAccess>>
                listOrganizationServiceAccountAccess(
                        final UUID organizationId,
                        final UUID serviceAccountId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationServiceAccountAccess(
                            organizationId, serviceAccountId, requestOptions)
                    .sendRawAsync();
        }
    }
}
