// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IssueS3KeyRequest;
import cloud.hyperfluid.models.IssueScopedS3KeyRequest;
import cloud.hyperfluid.models.IssuedS3Key;
import cloud.hyperfluid.models.IssuedScopedS3Key;
import cloud.hyperfluid.models.RevokedS3Key;
import cloud.hyperfluid.models.S3KeyListEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code s3_long_lived_keys} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class S3LongLivedKeysAsync {
    private final S3LongLivedKeys sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public S3LongLivedKeysAsync(S3LongLivedKeys sync) {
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
    public CompletableFuture<List<S3KeyListEntry>> listHarborS3Keys(final UUID harborId) {
        return listHarborS3Keys(
                harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> listHarborS3Keys(
            final UUID harborId, final S3LongLivedKeysListHarborS3KeysOptions options) {
        return listHarborS3Keys(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> listHarborS3Keys(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborS3Keys(
                harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<S3KeyListEntry>> listHarborS3Keys(
            final UUID harborId,
            final S3LongLivedKeysListHarborS3KeysOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborS3Keys(harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IssuedS3Key> createHarborS3Key(
            final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
        return createHarborS3Key(harborId, issueS3KeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IssuedS3Key> createHarborS3Key(
            final UUID harborId,
            final IssueS3KeyRequest issueS3KeyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateHarborS3Key(harborId, issueS3KeyRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revokeS3Key(final UUID harborId, final UUID keyId) {
        return revokeS3Key(
                harborId, keyId, S3LongLivedKeysRevokeS3KeyOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revokeS3Key(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysRevokeS3KeyOptions options) {
        return revokeS3Key(harborId, keyId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RevokedS3Key> revokeS3Key(
            final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
        return revokeS3Key(
                harborId, keyId, S3LongLivedKeysRevokeS3KeyOptions.none(), requestOptions);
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
    public CompletableFuture<RevokedS3Key> revokeS3Key(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysRevokeS3KeyOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRevokeS3Key(harborId, keyId, options, requestOptions).sendAsync();
    }

    /**
     * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under each)
     * and a chosen set of data-plane verbs shared across all of them.
     *
     * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
     * account, the console creates a dedicated, customer-owned one carrying exactly the requested
     * grants and mints the key for it. The account is a normal service account — visible in IAM,
     * deletable by the customer — so revoking the key is either revoking it or deleting the
     * account. The grants are unanchored (not platform-owned), so the customer keeps full control
     * of them.
     *
     * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
     * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
     * granted under that same tenant. This is correct only because all requested buckets belong to
     * that one resolved zone — the frontend must only ever offer same-zone buckets in the picker.
     * See [<code>scoped_bucket_paths</code>].
     *
     * <p>If anything after the account is created fails, the account is torn down best-effort so a
     * half-provisioned identity is not left behind.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueScopedS3KeyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IssuedScopedS3Key> createHarborScopedS3Key(
            final UUID harborId, final IssueScopedS3KeyRequest issueScopedS3KeyRequest) {
        return createHarborScopedS3Key(harborId, issueScopedS3KeyRequest, RequestOptions.none());
    }

    /**
     * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under each)
     * and a chosen set of data-plane verbs shared across all of them.
     *
     * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
     * account, the console creates a dedicated, customer-owned one carrying exactly the requested
     * grants and mints the key for it. The account is a normal service account — visible in IAM,
     * deletable by the customer — so revoking the key is either revoking it or deleting the
     * account. The grants are unanchored (not platform-owned), so the customer keeps full control
     * of them.
     *
     * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
     * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
     * granted under that same tenant. This is correct only because all requested buckets belong to
     * that one resolved zone — the frontend must only ever offer same-zone buckets in the picker.
     * See [<code>scoped_bucket_paths</code>].
     *
     * <p>If anything after the account is created fails, the account is torn down best-effort so a
     * half-provisioned identity is not left behind.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueScopedS3KeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IssuedScopedS3Key> createHarborScopedS3Key(
            final UUID harborId,
            final IssueScopedS3KeyRequest issueScopedS3KeyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateHarborScopedS3Key(
                        harborId, issueScopedS3KeyRequest, requestOptions)
                .sendAsync();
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
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> listHarborS3Keys(
                final UUID harborId) {
            return listHarborS3Keys(
                    harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> listHarborS3Keys(
                final UUID harborId, final S3LongLivedKeysListHarborS3KeysOptions options) {
            return listHarborS3Keys(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> listHarborS3Keys(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborS3Keys(
                    harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<S3KeyListEntry>>> listHarborS3Keys(
                final UUID harborId,
                final S3LongLivedKeysListHarborS3KeysOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHarborS3Keys(harborId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedS3Key>> createHarborS3Key(
                final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
            return createHarborS3Key(harborId, issueS3KeyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedS3Key>> createHarborS3Key(
                final UUID harborId,
                final IssueS3KeyRequest issueS3KeyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateHarborS3Key(harborId, issueS3KeyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokedS3Key>> revokeS3Key(
                final UUID harborId, final UUID keyId) {
            return revokeS3Key(
                    harborId,
                    keyId,
                    S3LongLivedKeysRevokeS3KeyOptions.none(),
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
        public CompletableFuture<ApiResponse<RevokedS3Key>> revokeS3Key(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysRevokeS3KeyOptions options) {
            return revokeS3Key(harborId, keyId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokedS3Key>> revokeS3Key(
                final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
            return revokeS3Key(
                    harborId, keyId, S3LongLivedKeysRevokeS3KeyOptions.none(), requestOptions);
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
        public CompletableFuture<ApiResponse<RevokedS3Key>> revokeS3Key(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysRevokeS3KeyOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRevokeS3Key(harborId, keyId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under
         * each) and a chosen set of data-plane verbs shared across all of them.
         *
         * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
         * account, the console creates a dedicated, customer-owned one carrying exactly the
         * requested grants and mints the key for it. The account is a normal service account —
         * visible in IAM, deletable by the customer — so revoking the key is either revoking it or
         * deleting the account. The grants are unanchored (not platform-owned), so the customer
         * keeps full control of them.
         *
         * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
         * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
         * granted under that same tenant. This is correct only because all requested buckets belong
         * to that one resolved zone — the frontend must only ever offer same-zone buckets in the
         * picker. See [<code>scoped_bucket_paths</code>].
         *
         * <p>If anything after the account is created fails, the account is torn down best-effort
         * so a half-provisioned identity is not left behind.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueScopedS3KeyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedScopedS3Key>> createHarborScopedS3Key(
                final UUID harborId, final IssueScopedS3KeyRequest issueScopedS3KeyRequest) {
            return createHarborScopedS3Key(
                    harborId, issueScopedS3KeyRequest, RequestOptions.none());
        }

        /**
         * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under
         * each) and a chosen set of data-plane verbs shared across all of them.
         *
         * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
         * account, the console creates a dedicated, customer-owned one carrying exactly the
         * requested grants and mints the key for it. The account is a normal service account —
         * visible in IAM, deletable by the customer — so revoking the key is either revoking it or
         * deleting the account. The grants are unanchored (not platform-owned), so the customer
         * keeps full control of them.
         *
         * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
         * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
         * granted under that same tenant. This is correct only because all requested buckets belong
         * to that one resolved zone — the frontend must only ever offer same-zone buckets in the
         * picker. See [<code>scoped_bucket_paths</code>].
         *
         * <p>If anything after the account is created fails, the account is torn down best-effort
         * so a half-provisioned identity is not left behind.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueScopedS3KeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedScopedS3Key>> createHarborScopedS3Key(
                final UUID harborId,
                final IssueScopedS3KeyRequest issueScopedS3KeyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateHarborScopedS3Key(
                            harborId, issueScopedS3KeyRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
