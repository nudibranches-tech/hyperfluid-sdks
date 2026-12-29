// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BucketTagsView;
import cloud.hyperfluid.models.SetBucketTagsRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code buckets.tags} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BucketsTagsAsync {
    private final BucketsTags sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BucketsTagsAsync(BucketsTags sync) {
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
     * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
     * returned view is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketTagsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BucketTagsView> update(
            final UUID harborId,
            final String bucketName,
            final SetBucketTagsRequest setBucketTagsRequest) {
        return update(harborId, bucketName, setBucketTagsRequest, RequestOptions.none());
    }

    /**
     * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
     * returned view is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketTagsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketTagsView> update(
            final UUID harborId,
            final String bucketName,
            final SetBucketTagsRequest setBucketTagsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(harborId, bucketName, setBucketTagsRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with it
     * unavailable (a create-time tag set the zone refused) the setting is removed altogether, so
     * the bucket's other changes stop waiting on it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID harborId, final String bucketName) {
        return delete(harborId, bucketName, RequestOptions.none());
    }

    /**
     * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with it
     * unavailable (a create-time tag set the zone refused) the setting is removed altogether, so
     * the bucket's other changes stop waiting on it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeDelete(harborId, bucketName, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
         * returned view is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketTagsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketTagsView>> update(
                final UUID harborId,
                final String bucketName,
                final SetBucketTagsRequest setBucketTagsRequest) {
            return update(harborId, bucketName, setBucketTagsRequest, RequestOptions.none());
        }

        /**
         * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
         * returned view is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketTagsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketTagsView>> update(
                final UUID harborId,
                final String bucketName,
                final SetBucketTagsRequest setBucketTagsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(harborId, bucketName, setBucketTagsRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with
         * it unavailable (a create-time tag set the zone refused) the setting is removed
         * altogether, so the bucket's other changes stop waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId, final String bucketName) {
            return delete(harborId, bucketName, RequestOptions.none());
        }

        /**
         * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with
         * it unavailable (a create-time tag set the zone refused) the setting is removed
         * altogether, so the bucket's other changes stop waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeDelete(harborId, bucketName, requestOptions).sendRawAsync();
        }
    }
}
