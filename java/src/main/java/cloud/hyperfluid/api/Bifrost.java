// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.BifrostFeatureStatusResponse;
import cloud.hyperfluid.models.BifrostInfoResponse;

import okhttp3.HttpUrl;

import java.util.List;

/**
 * The {@code bifrost} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Bifrost {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Bifrost(HyperfluidHttpClient client) {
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
     * Handler to get the current Bifrost feature configuration
     *
     * @return the response body
     */
    public BifrostFeatureStatusResponse listFeatures() {
        return listFeatures(RequestOptions.none());
    }

    /**
     * Handler to get the current Bifrost feature configuration
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostFeatureStatusResponse listFeatures(final RequestOptions requestOptions) {
        return exchangeListFeatures(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostFeatureStatusResponse> exchangeListFeatures(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/bifrost/features").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(BifrostFeatureStatusResponse.class);
    }

    /**
     * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
     *
     * @return the response body
     */
    public BifrostInfoResponse retrieveInfo() {
        return retrieveInfo(RequestOptions.none());
    }

    /**
     * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostInfoResponse retrieveInfo(final RequestOptions requestOptions) {
        return exchangeRetrieveInfo(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostInfoResponse> exchangeRetrieveInfo(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/bifrost/info").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(BifrostInfoResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Handler to get the current Bifrost feature configuration
         *
         * @return the status, headers and body
         */
        public ApiResponse<BifrostFeatureStatusResponse> listFeatures() {
            return listFeatures(RequestOptions.none());
        }

        /**
         * Handler to get the current Bifrost feature configuration
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostFeatureStatusResponse> listFeatures(
                final RequestOptions requestOptions) {
            return Bifrost.this.exchangeListFeatures(requestOptions).sendRaw();
        }

        /**
         * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
         *
         * @return the status, headers and body
         */
        public ApiResponse<BifrostInfoResponse> retrieveInfo() {
            return retrieveInfo(RequestOptions.none());
        }

        /**
         * Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostInfoResponse> retrieveInfo(final RequestOptions requestOptions) {
            return Bifrost.this.exchangeRetrieveInfo(requestOptions).sendRaw();
        }
    }
}
