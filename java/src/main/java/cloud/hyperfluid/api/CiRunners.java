// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.RunnerFlavorCatalogResponse;

import okhttp3.HttpUrl;

/**
 * The {@code ci_runners} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class CiRunners {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CiRunners(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/ci/runner-flavors}.
     *
     * @return the response body
     */
    public RunnerFlavorCatalogResponse listRunnerFlavors() {
        return listRunnerFlavors(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/ci/runner-flavors}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RunnerFlavorCatalogResponse listRunnerFlavors(final RequestOptions requestOptions) {
        return exchangeListRunnerFlavors(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RunnerFlavorCatalogResponse> exchangeListRunnerFlavors(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/ci/runner-flavors").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(RunnerFlavorCatalogResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/ci/runner-flavors}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<RunnerFlavorCatalogResponse> listRunnerFlavors() {
            return listRunnerFlavors(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/ci/runner-flavors}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RunnerFlavorCatalogResponse> listRunnerFlavors(
                final RequestOptions requestOptions) {
            return CiRunners.this.exchangeListRunnerFlavors(requestOptions).sendRaw();
        }
    }
}
