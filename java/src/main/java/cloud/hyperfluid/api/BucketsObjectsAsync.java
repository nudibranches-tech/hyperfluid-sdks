// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BucketObjectDetails;
import cloud.hyperfluid.models.BucketObjectListing;
import cloud.hyperfluid.models.DeletePrefixResult;
import cloud.hyperfluid.streaming.BinaryResponse;
import cloud.hyperfluid.streaming.Upload;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code buckets.objects} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BucketsObjectsAsync {
    private final BucketsObjects sync;
    private final WithRawResponse withRawResponse;

    private final BucketsObjectsVersionsAsync versions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BucketsObjectsAsync(BucketsObjects sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.versions = new BucketsObjectsVersionsAsync(sync.versions());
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
     * The {@code versions} operations.
     *
     * @return the operations
     */
    public BucketsObjectsVersionsAsync versions() {
        return versions;
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> list(
            final UUID harborId, final String bucketName) {
        return list(harborId, bucketName, BucketsObjectsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> list(
            final UUID harborId, final String bucketName, final BucketsObjectsListOptions options) {
        return list(harborId, bucketName, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> list(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return list(harborId, bucketName, BucketsObjectsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> list(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, bucketName, options, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID harborId, final String bucketName, final String key) {
        return delete(harborId, bucketName, key, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(harborId, bucketName, key, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectDetails> listDetails(
            final UUID harborId, final String bucketName, final String key) {
        return listDetails(harborId, bucketName, key, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectDetails> listDetails(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeListDetails(harborId, bucketName, key, requestOptions).sendAsync();
    }

    /**
     * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only these
     * bytes.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID harborId, final String bucketName, final String key) {
        return download(
                harborId,
                bucketName,
                key,
                BucketsObjectsDownloadOptions.none(),
                RequestOptions.none());
    }

    /**
     * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only these
     * bytes.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param options the optional parameters
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID harborId,
            final String bucketName,
            final String key,
            final BucketsObjectsDownloadOptions options) {
        return download(harborId, bucketName, key, options, RequestOptions.none());
    }

    /**
     * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only these
     * bytes.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return download(
                harborId, bucketName, key, BucketsObjectsDownloadOptions.none(), requestOptions);
    }

    /**
     * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only these
     * bytes.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID harborId,
            final String bucketName,
            final String key,
            final BucketsObjectsDownloadOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDownload(harborId, bucketName, key, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param prefix the {@code prefix} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<DeletePrefixResult> deletePrefix(
            final UUID harborId, final String bucketName, final String prefix) {
        return deletePrefix(harborId, bucketName, prefix, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param prefix the {@code prefix} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DeletePrefixResult> deletePrefix(
            final UUID harborId,
            final String bucketName,
            final String prefix,
            final RequestOptions requestOptions) {
        return sync.exchangeDeletePrefix(harborId, bucketName, prefix, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> upload(
            final UUID harborId, final String bucketName, final String key, final Upload body) {
        return upload(harborId, bucketName, key, body, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> upload(
            final UUID harborId,
            final String bucketName,
            final String key,
            final Upload body,
            final RequestOptions requestOptions) {
        return sync.exchangeUpload(harborId, bucketName, key, body, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code versions} operations.
         *
         * @return the operations
         */
        public BucketsObjectsVersionsAsync.WithRawResponse versions() {
            return BucketsObjectsAsync.this.versions.withRawResponse();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> list(
                final UUID harborId, final String bucketName) {
            return list(
                    harborId, bucketName, BucketsObjectsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsObjectsListOptions options) {
            return list(harborId, bucketName, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> list(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return list(harborId, bucketName, BucketsObjectsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsObjectsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, bucketName, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId, final String bucketName, final String key) {
            return delete(harborId, bucketName, key, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(harborId, bucketName, key, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectDetails>> listDetails(
                final UUID harborId, final String bucketName, final String key) {
            return listDetails(harborId, bucketName, key, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectDetails>> listDetails(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeListDetails(harborId, bucketName, key, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only
         * these bytes.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID harborId, final String bucketName, final String key) {
            return download(
                    harborId,
                    bucketName,
                    key,
                    BucketsObjectsDownloadOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only
         * these bytes.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID harborId,
                final String bucketName,
                final String key,
                final BucketsObjectsDownloadOptions options) {
            return download(harborId, bucketName, key, options, RequestOptions.none());
        }

        /**
         * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only
         * these bytes.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return download(
                    harborId,
                    bucketName,
                    key,
                    BucketsObjectsDownloadOptions.none(),
                    requestOptions);
        }

        /**
         * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only
         * these bytes.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID harborId,
                final String bucketName,
                final String key,
                final BucketsObjectsDownloadOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDownload(harborId, bucketName, key, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param prefix the {@code prefix} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeletePrefixResult>> deletePrefix(
                final UUID harborId, final String bucketName, final String prefix) {
            return deletePrefix(harborId, bucketName, prefix, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param prefix the {@code prefix} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeletePrefixResult>> deletePrefix(
                final UUID harborId,
                final String bucketName,
                final String prefix,
                final RequestOptions requestOptions) {
            return sync.exchangeDeletePrefix(harborId, bucketName, prefix, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> upload(
                final UUID harborId, final String bucketName, final String key, final Upload body) {
            return upload(harborId, bucketName, key, body, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> upload(
                final UUID harborId,
                final String bucketName,
                final String key,
                final Upload body,
                final RequestOptions requestOptions) {
            return sync.exchangeUpload(harborId, bucketName, key, body, requestOptions)
                    .sendRawAsync();
        }
    }
}
