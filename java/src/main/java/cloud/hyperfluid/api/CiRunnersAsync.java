// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RunnerFlavorCatalogResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code ci_runners} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CiRunnersAsync {
    private final CiRunners sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CiRunnersAsync(CiRunners sync) {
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
     * {@code GET /api/v1/ci/runner-flavors}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<RunnerFlavorCatalogResponse> listRunnerFlavors() {
        return listRunnerFlavors(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/ci/runner-flavors}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RunnerFlavorCatalogResponse> listRunnerFlavors(
            final RequestOptions requestOptions) {
        return sync.exchangeListRunnerFlavors(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/ci/runner-flavors}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunnerFlavorCatalogResponse>> listRunnerFlavors() {
            return listRunnerFlavors(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/ci/runner-flavors}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunnerFlavorCatalogResponse>> listRunnerFlavors(
                final RequestOptions requestOptions) {
            return sync.exchangeListRunnerFlavors(requestOptions).sendRawAsync();
        }
    }
}
