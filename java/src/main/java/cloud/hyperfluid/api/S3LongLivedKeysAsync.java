// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IssueScopedS3KeyRequest;
import cloud.hyperfluid.models.IssuedScopedS3Key;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code s3_long_lived_keys} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class S3LongLivedKeysAsync {
    private final S3LongLivedKeys sync;
    private final WithRawResponse withRawResponse;

    private final S3LongLivedKeysS3KeysAsync s3Keys;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public S3LongLivedKeysAsync(S3LongLivedKeys sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.s3Keys = new S3LongLivedKeysS3KeysAsync(sync.s3Keys());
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
     * The {@code s3_keys} operations.
     *
     * @return the operations
     */
    public S3LongLivedKeysS3KeysAsync s3Keys() {
        return s3Keys;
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
         * The {@code s3_keys} operations.
         *
         * @return the operations
         */
        public S3LongLivedKeysS3KeysAsync.WithRawResponse s3Keys() {
            return S3LongLivedKeysAsync.this.s3Keys.withRawResponse();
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
