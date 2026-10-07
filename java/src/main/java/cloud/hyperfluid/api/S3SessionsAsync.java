// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.S3SessionCredentials;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code s3_sessions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class S3SessionsAsync {
    private final S3Sessions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public S3SessionsAsync(S3Sessions sync) {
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
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<S3SessionCredentials> create(final UUID harborId) {
        return create(harborId, S3SessionsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<S3SessionCredentials> create(
            final UUID harborId, final S3SessionsCreateOptions options) {
        return create(harborId, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<S3SessionCredentials> create(
            final UUID harborId, final RequestOptions requestOptions) {
        return create(harborId, S3SessionsCreateOptions.none(), requestOptions);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<S3SessionCredentials> create(
            final UUID harborId,
            final S3SessionsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(harborId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<S3SessionCredentials>> create(final UUID harborId) {
            return create(harborId, S3SessionsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<S3SessionCredentials>> create(
                final UUID harborId, final S3SessionsCreateOptions options) {
            return create(harborId, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<S3SessionCredentials>> create(
                final UUID harborId, final RequestOptions requestOptions) {
            return create(harborId, S3SessionsCreateOptions.none(), requestOptions);
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-sessions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<S3SessionCredentials>> create(
                final UUID harborId,
                final S3SessionsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(harborId, options, requestOptions).sendRawAsync();
        }
    }
}
