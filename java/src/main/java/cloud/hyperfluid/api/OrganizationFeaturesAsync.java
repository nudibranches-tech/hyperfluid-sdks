// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgFeaturesResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code organization_features} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrganizationFeaturesAsync {
    private final OrganizationFeatures sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrganizationFeaturesAsync(OrganizationFeatures sync) {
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
     * Effective feature flags for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgFeaturesResponse> listOrgFeatures(final UUID organizationId) {
        return listOrgFeatures(organizationId, RequestOptions.none());
    }

    /**
     * Effective feature flags for the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgFeaturesResponse> listOrgFeatures(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrgFeatures(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Effective feature flags for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgFeaturesResponse>> listOrgFeatures(
                final UUID organizationId) {
            return listOrgFeatures(organizationId, RequestOptions.none());
        }

        /**
         * Effective feature flags for the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgFeaturesResponse>> listOrgFeatures(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrgFeatures(organizationId, requestOptions).sendRawAsync();
        }
    }
}
