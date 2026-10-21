// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IssueS3KeyRequest;
import cloud.hyperfluid.models.IssuedS3Key;
import cloud.hyperfluid.models.RevokedS3Key;
import cloud.hyperfluid.models.S3KeyListEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code s3_long_lived_keys.s3_keys} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class S3LongLivedKeysS3KeysAsync {
    private final S3LongLivedKeysS3Keys sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public S3LongLivedKeysS3KeysAsync(S3LongLivedKeysS3Keys sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> list(final UUID harborId) {
        return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> list(
            final UUID harborId, final S3LongLivedKeysS3KeysListOptions options) {
        return list(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> list(
            final UUID harborId, final RequestOptions requestOptions) {
        return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> list(
            final UUID harborId,
            final S3LongLivedKeysS3KeysListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IssuedS3Key> create(
            final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
        return create(harborId, issueS3KeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IssuedS3Key> create(
            final UUID harborId,
            final IssueS3KeyRequest issueS3KeyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(harborId, issueS3KeyRequest, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revoke(final UUID harborId, final UUID keyId) {
        return revoke(
                harborId, keyId, S3LongLivedKeysS3KeysRevokeOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revoke(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysS3KeysRevokeOptions options) {
        return revoke(harborId, keyId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revoke(
            final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
        return revoke(harborId, keyId, S3LongLivedKeysS3KeysRevokeOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revoke(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysS3KeysRevokeOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRevoke(harborId, keyId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> list(final UUID harborId) {
            return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> list(
                final UUID harborId, final S3LongLivedKeysS3KeysListOptions options) {
            return list(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> list(
                final UUID harborId, final RequestOptions requestOptions) {
            return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> list(
                final UUID harborId,
                final S3LongLivedKeysS3KeysListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedS3Key>> create(
                final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
            return create(harborId, issueS3KeyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedS3Key>> create(
                final UUID harborId,
                final IssueS3KeyRequest issueS3KeyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(harborId, issueS3KeyRequest, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokedS3Key>> revoke(
                final UUID harborId, final UUID keyId) {
            return revoke(
                    harborId,
                    keyId,
                    S3LongLivedKeysS3KeysRevokeOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokedS3Key>> revoke(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysS3KeysRevokeOptions options) {
            return revoke(harborId, keyId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokedS3Key>> revoke(
                final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
            return revoke(
                    harborId, keyId, S3LongLivedKeysS3KeysRevokeOptions.none(), requestOptions);
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokedS3Key>> revoke(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysS3KeysRevokeOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRevoke(harborId, keyId, options, requestOptions).sendRawAsync();
        }
    }
}
