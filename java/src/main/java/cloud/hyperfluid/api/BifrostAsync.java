// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BifrostFeatureStatusResponse;
import cloud.hyperfluid.models.BifrostInfoResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code bifrost} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BifrostAsync {
    private final Bifrost sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BifrostAsync(Bifrost sync) {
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
     * Handler to get the current Bifrost feature configuration
     *
     * @return the response body, once received
     */
    public CompletableFuture<BifrostFeatureStatusResponse> listFeatures() {
        return listFeatures(RequestOptions.none());
    }

    /**
     * Handler to get the current Bifrost feature configuration
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostFeatureStatusResponse> listFeatures(
            final RequestOptions requestOptions) {
        return sync.exchangeListFeatures(requestOptions).sendAsync();
    }

    /**
     * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
     *
     * @return the response body, once received
     */
    public CompletableFuture<BifrostInfoResponse> retrieveInfo() {
        return retrieveInfo(RequestOptions.none());
    }

    /**
     * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostInfoResponse> retrieveInfo(
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveInfo(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Handler to get the current Bifrost feature configuration
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostFeatureStatusResponse>> listFeatures() {
            return listFeatures(RequestOptions.none());
        }

        /**
         * Handler to get the current Bifrost feature configuration
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostFeatureStatusResponse>> listFeatures(
                final RequestOptions requestOptions) {
            return sync.exchangeListFeatures(requestOptions).sendRawAsync();
        }

        /**
         * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostInfoResponse>> retrieveInfo() {
            return retrieveInfo(RequestOptions.none());
        }

        /**
         * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostInfoResponse>> retrieveInfo(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveInfo(requestOptions).sendRawAsync();
        }
    }
}
