// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.CliVersionResponse;

import okhttp3.HttpUrl;

import java.util.List;

/**
 * The {@code cli} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Cli {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Cli(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/cli/version}.
     *
     * @return the response body
     */
    public CliVersionResponse retrieveVersion() {
        return retrieveVersion(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/cli/version}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CliVersionResponse retrieveVersion(final RequestOptions requestOptions) {
        return exchangeRetrieveVersion(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CliVersionResponse> exchangeRetrieveVersion(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/cli/version").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CliVersionResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/cli/version}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<CliVersionResponse> retrieveVersion() {
            return retrieveVersion(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/cli/version}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CliVersionResponse> retrieveVersion(
                final RequestOptions requestOptions) {
            return Cli.this.exchangeRetrieveVersion(requestOptions).sendRaw();
        }
    }
}
