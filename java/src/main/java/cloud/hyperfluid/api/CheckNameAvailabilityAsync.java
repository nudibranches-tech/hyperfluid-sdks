// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CheckNameAvailabilityResponseData;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code check_name_availability} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CheckNameAvailabilityAsync {
    private final CheckNameAvailability sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CheckNameAvailabilityAsync(CheckNameAvailability sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CheckNameAvailabilityResponseData> checkHarborNameAvailable(
            final UUID organizationId, final String name) {
        return checkHarborNameAvailable(organizationId, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckNameAvailabilityResponseData> checkHarborNameAvailable(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeCheckHarborNameAvailable(organizationId, name, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckNameAvailabilityResponseData>>
                checkHarborNameAvailable(final UUID organizationId, final String name) {
            return checkHarborNameAvailable(organizationId, name, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckNameAvailabilityResponseData>>
                checkHarborNameAvailable(
                        final UUID organizationId,
                        final String name,
                        final RequestOptions requestOptions) {
            return sync.exchangeCheckHarborNameAvailable(organizationId, name, requestOptions)
                    .sendRawAsync();
        }
    }
}
