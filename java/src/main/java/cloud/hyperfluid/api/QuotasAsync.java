// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ListQuotaProfilesResponse;
import cloud.hyperfluid.models.OrganizationQuotaResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code quotas} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class QuotasAsync {
    private final Quotas sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public QuotasAsync(Quotas sync) {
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
     * Get quota overview for an organization (profile + current usage).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationQuotaResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Get quota overview for an organization (profile + current usage).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationQuotaResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * List all available quota profiles (plans).
     *
     * @return the response body, once received
     */
    public CompletableFuture<ListQuotaProfilesResponse> listQuotaProfiles() {
        return listQuotaProfiles(RequestOptions.none());
    }

    /**
     * List all available quota profiles (plans).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListQuotaProfilesResponse> listQuotaProfiles(
            final RequestOptions requestOptions) {
        return sync.exchangeListQuotaProfiles(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get quota overview for an organization (profile + current usage).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationQuotaResponse>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Get quota overview for an organization (profile + current usage).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationQuotaResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * List all available quota profiles (plans).
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListQuotaProfilesResponse>> listQuotaProfiles() {
            return listQuotaProfiles(RequestOptions.none());
        }

        /**
         * List all available quota profiles (plans).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListQuotaProfilesResponse>> listQuotaProfiles(
                final RequestOptions requestOptions) {
            return sync.exchangeListQuotaProfiles(requestOptions).sendRawAsync();
        }
    }
}
