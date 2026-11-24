// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BucketObjectVersionListing;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code buckets.objects.versions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BucketsObjectsVersionsAsync {
    private final BucketsObjectsVersions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BucketsObjectsVersionsAsync(BucketsObjectsVersions sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectVersionListing> list(
            final UUID harborId, final String bucketName) {
        return list(
                harborId,
                bucketName,
                BucketsObjectsVersionsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectVersionListing> list(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsVersionsListOptions options) {
        return list(harborId, bucketName, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectVersionListing> list(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return list(harborId, bucketName, BucketsObjectsVersionsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectVersionListing> list(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsVersionsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, bucketName, options, requestOptions).sendAsync();
    }

    /**
     * Deletes one version for good, or removes a delete marker (which makes the version under it
     * current again). Nothing brings a deleted version back.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param versionId the {@code version_id} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId) {
        return delete(harborId, bucketName, key, versionId, RequestOptions.none());
    }

    /**
     * Deletes one version for good, or removes a delete marker (which makes the version under it
     * current again). Nothing brings a deleted version back.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param versionId the {@code version_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(harborId, bucketName, key, versionId, requestOptions)
                .sendAsync();
    }

    /**
     * Makes an old version the current one again by copying it onto its key: the history keeps
     * every version, the restored one included. Objects over 5 GiB cannot be restored this way (the
     * single-request copy limit).
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param versionId the {@code version_id} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> restore(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId) {
        return restore(harborId, bucketName, key, versionId, RequestOptions.none());
    }

    /**
     * Makes an old version the current one again by copying it onto its key: the history keeps
     * every version, the restored one included. Objects over 5 GiB cannot be restored this way (the
     * single-request copy limit).
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param versionId the {@code version_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> restore(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId,
            final RequestOptions requestOptions) {
        return sync.exchangeRestore(harborId, bucketName, key, versionId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectVersionListing>> list(
                final UUID harborId, final String bucketName) {
            return list(
                    harborId,
                    bucketName,
                    BucketsObjectsVersionsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectVersionListing>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsObjectsVersionsListOptions options) {
            return list(harborId, bucketName, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectVersionListing>> list(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return list(
                    harborId, bucketName, BucketsObjectsVersionsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectVersionListing>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsObjectsVersionsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, bucketName, options, requestOptions).sendRawAsync();
        }

        /**
         * Deletes one version for good, or removes a delete marker (which makes the version under
         * it current again). Nothing brings a deleted version back.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param versionId the {@code version_id} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId,
                final String bucketName,
                final String key,
                final String versionId) {
            return delete(harborId, bucketName, key, versionId, RequestOptions.none());
        }

        /**
         * Deletes one version for good, or removes a delete marker (which makes the version under
         * it current again). Nothing brings a deleted version back.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param versionId the {@code version_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId,
                final String bucketName,
                final String key,
                final String versionId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(harborId, bucketName, key, versionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Makes an old version the current one again by copying it onto its key: the history keeps
         * every version, the restored one included. Objects over 5 GiB cannot be restored this way
         * (the single-request copy limit).
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param versionId the {@code version_id} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> restore(
                final UUID harborId,
                final String bucketName,
                final String key,
                final String versionId) {
            return restore(harborId, bucketName, key, versionId, RequestOptions.none());
        }

        /**
         * Makes an old version the current one again by copying it onto its key: the history keeps
         * every version, the restored one included. Objects over 5 GiB cannot be restored this way
         * (the single-request copy limit).
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param versionId the {@code version_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> restore(
                final UUID harborId,
                final String bucketName,
                final String key,
                final String versionId,
                final RequestOptions requestOptions) {
            return sync.exchangeRestore(harborId, bucketName, key, versionId, requestOptions)
                    .sendRawAsync();
        }
    }
}
