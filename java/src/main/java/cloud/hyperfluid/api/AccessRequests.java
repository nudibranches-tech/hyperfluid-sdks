// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ServiceAccountAccess;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code access_requests} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AccessRequests {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AccessRequestsAccess access;

    private final AccessRequestsApprovalRules approvalRules;

    private final AccessRequestsRequests requests;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AccessRequests(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.access = new AccessRequestsAccess(client);

        this.approvalRules = new AccessRequestsApprovalRules(client);

        this.requests = new AccessRequestsRequests(client);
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
    public AccessRequestsAccess access() {
        return access;
    }

    /**
     * The {@code approval_rules} operations.
     *
     * @return the operations
     */
    public AccessRequestsApprovalRules approvalRules() {
        return approvalRules;
    }

    /**
     * The {@code requests} operations.
     *
     * @return the operations
     */
    public AccessRequestsRequests requests() {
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
     * @return the response body
     */
    public ServiceAccountAccess listOrganizationServiceAccountAccess(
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
     * @return the response body
     */
    public ServiceAccountAccess listOrganizationServiceAccountAccess(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationServiceAccountAccess(
                        organizationId, serviceAccountId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountAccess>
            exchangeListOrganizationServiceAccountAccess(
                    final UUID organizationId,
                    final UUID serviceAccountId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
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
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("access")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ServiceAccountAccess.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code access} operations.
         *
         * @return the operations
         */
        public AccessRequestsAccess.WithRawResponse access() {
            return AccessRequests.this.access.withRawResponse();
        }

        /**
         * The {@code approval_rules} operations.
         *
         * @return the operations
         */
        public AccessRequestsApprovalRules.WithRawResponse approvalRules() {
            return AccessRequests.this.approvalRules.withRawResponse();
        }

        /**
         * The {@code requests} operations.
         *
         * @return the operations
         */
        public AccessRequestsRequests.WithRawResponse requests() {
            return AccessRequests.this.requests.withRawResponse();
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountAccess> listOrganizationServiceAccountAccess(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountAccess> listOrganizationServiceAccountAccess(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return AccessRequests.this
                    .exchangeListOrganizationServiceAccountAccess(
                            organizationId, serviceAccountId, requestOptions)
                    .sendRaw();
        }
    }
}
