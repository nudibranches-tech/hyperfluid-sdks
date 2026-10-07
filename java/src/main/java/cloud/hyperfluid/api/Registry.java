// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RegistryTokenResponse;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code registry} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Registry {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Registry(HyperfluidHttpClient client) {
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
     * {@code GET /registry/token}.
     *
     * @return the response body
     */
    public RegistryTokenResponse retrieveToken() {
        return retrieveToken(RegistryRetrieveTokenOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /registry/token}.
     *
     * @param options the optional parameters
     * @return the response body
     */
    public RegistryTokenResponse retrieveToken(final RegistryRetrieveTokenOptions options) {
        return retrieveToken(options, RequestOptions.none());
    }

    /**
     * {@code GET /registry/token}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryTokenResponse retrieveToken(final RequestOptions requestOptions) {
        return retrieveToken(RegistryRetrieveTokenOptions.none(), requestOptions);
    }

    /**
     * {@code GET /registry/token}.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryTokenResponse retrieveToken(
            final RegistryRetrieveTokenOptions options, final RequestOptions requestOptions) {
        return exchangeRetrieveToken(options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryTokenResponse> exchangeRetrieveToken(
            final RegistryRetrieveTokenOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("registry/token");
        String value1 = options.service().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("service", value1);
        }
        String value2 = options.scope().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("scope", value2);
        }
        Boolean value3 = options.offlineToken().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("offline_token", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "503")
                .options(requestOptions)
                .returning(RegistryTokenResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /registry/token}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<RegistryTokenResponse> retrieveToken() {
            return retrieveToken(RegistryRetrieveTokenOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /registry/token}.
         *
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RegistryTokenResponse> retrieveToken(
                final RegistryRetrieveTokenOptions options) {
            return retrieveToken(options, RequestOptions.none());
        }

        /**
         * {@code GET /registry/token}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryTokenResponse> retrieveToken(
                final RequestOptions requestOptions) {
            return retrieveToken(RegistryRetrieveTokenOptions.none(), requestOptions);
        }

        /**
         * {@code GET /registry/token}.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryTokenResponse> retrieveToken(
                final RegistryRetrieveTokenOptions options, final RequestOptions requestOptions) {
            return Registry.this.exchangeRetrieveToken(options, requestOptions).sendRaw();
        }
    }
}
