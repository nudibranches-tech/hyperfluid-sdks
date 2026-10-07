// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.SharedModelResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code shared_models} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class SharedModels {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SharedModels(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/shared-models}.
     *
     * @return the response body
     */
    public List<SharedModelResponse> list() {
        return list(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/shared-models}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SharedModelResponse> list(final RequestOptions requestOptions) {
        return exchangeList(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SharedModelResponse>> exchangeList(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/shared-models").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<SharedModelResponse>>() {});
    }

    /**
     * {@code GET /api/v1/shared-models/{name}}.
     *
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public SharedModelResponse retrieve(final String name) {
        return retrieve(name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/shared-models/{name}}.
     *
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SharedModelResponse retrieve(final String name, final RequestOptions requestOptions) {
        return exchangeRetrieve(name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SharedModelResponse> exchangeRetrieve(
            final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/shared-models")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(SharedModelResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/shared-models}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<SharedModelResponse>> list() {
            return list(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/shared-models}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SharedModelResponse>> list(final RequestOptions requestOptions) {
            return SharedModels.this.exchangeList(requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/shared-models/{name}}.
         *
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SharedModelResponse> retrieve(final String name) {
            return retrieve(name, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/shared-models/{name}}.
         *
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SharedModelResponse> retrieve(
                final String name, final RequestOptions requestOptions) {
            return SharedModels.this.exchangeRetrieve(name, requestOptions).sendRaw();
        }
    }
}
