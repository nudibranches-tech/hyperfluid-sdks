// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.S3SessionCredentials;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code s3_sessions} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class S3Sessions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public S3Sessions(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public S3SessionCredentials create(final UUID harborId) {
        return create(harborId, S3SessionsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public S3SessionCredentials create(final UUID harborId, final S3SessionsCreateOptions options) {
        return create(harborId, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public S3SessionCredentials create(final UUID harborId, final RequestOptions requestOptions) {
        return create(harborId, S3SessionsCreateOptions.none(), requestOptions);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public S3SessionCredentials create(
            final UUID harborId,
            final S3SessionsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<S3SessionCredentials> exchangeCreate(
            final UUID harborId,
            final S3SessionsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("s3-sessions");
        String value1 = options.zoneId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("zone_id", value1);
        }
        return client.call("POST", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404", "409")
                .options(requestOptions)
                .returning(S3SessionCredentials.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<S3SessionCredentials> create(final UUID harborId) {
            return create(harborId, S3SessionsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<S3SessionCredentials> create(
                final UUID harborId, final S3SessionsCreateOptions options) {
            return create(harborId, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<S3SessionCredentials> create(
                final UUID harborId, final RequestOptions requestOptions) {
            return create(harborId, S3SessionsCreateOptions.none(), requestOptions);
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<S3SessionCredentials> create(
                final UUID harborId,
                final S3SessionsCreateOptions options,
                final RequestOptions requestOptions) {
            return S3Sessions.this.exchangeCreate(harborId, options, requestOptions).sendRaw();
        }
    }
}
