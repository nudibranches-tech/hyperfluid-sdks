// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ArchiveDownloadResponse;
import cloud.hyperfluid.models.BucketArchiveOperation;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code buckets.archive_operations} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BucketsArchiveOperationsAsync {
    private final BucketsArchiveOperations sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BucketsArchiveOperationsAsync(BucketsArchiveOperations sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<BucketArchiveOperation>> list(
            final UUID harborId, final String bucketName) {
        return list(
                harborId,
                bucketName,
                BucketsArchiveOperationsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<BucketArchiveOperation>> list(
            final UUID harborId,
            final String bucketName,
            final BucketsArchiveOperationsListOptions options) {
        return list(harborId, bucketName, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<BucketArchiveOperation>> list(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return list(
                harborId, bucketName, BucketsArchiveOperationsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<BucketArchiveOperation>> list(
            final UUID harborId,
            final String bucketName,
            final BucketsArchiveOperationsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, bucketName, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketArchiveOperation> retrieve(
            final UUID harborId, final String bucketName, final UUID operationId) {
        return retrieve(harborId, bucketName, operationId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketArchiveOperation> retrieve(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(harborId, bucketName, operationId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ArchiveDownloadResponse> download(
            final UUID harborId, final String bucketName, final UUID operationId) {
        return download(
                harborId,
                bucketName,
                operationId,
                BucketsArchiveOperationsDownloadOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ArchiveDownloadResponse> download(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final BucketsArchiveOperationsDownloadOptions options) {
        return download(harborId, bucketName, operationId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArchiveDownloadResponse> download(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final RequestOptions requestOptions) {
        return download(
                harborId,
                bucketName,
                operationId,
                BucketsArchiveOperationsDownloadOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArchiveDownloadResponse> download(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final BucketsArchiveOperationsDownloadOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDownload(harborId, bucketName, operationId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> list(
                final UUID harborId, final String bucketName) {
            return list(
                    harborId,
                    bucketName,
                    BucketsArchiveOperationsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsArchiveOperationsListOptions options) {
            return list(harborId, bucketName, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> list(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return list(
                    harborId,
                    bucketName,
                    BucketsArchiveOperationsListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsArchiveOperationsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, bucketName, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> retrieve(
                final UUID harborId, final String bucketName, final UUID operationId) {
            return retrieve(harborId, bucketName, operationId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> retrieve(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(harborId, bucketName, operationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> download(
                final UUID harborId, final String bucketName, final UUID operationId) {
            return download(
                    harborId,
                    bucketName,
                    operationId,
                    BucketsArchiveOperationsDownloadOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> download(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final BucketsArchiveOperationsDownloadOptions options) {
            return download(harborId, bucketName, operationId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> download(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final RequestOptions requestOptions) {
            return download(
                    harborId,
                    bucketName,
                    operationId,
                    BucketsArchiveOperationsDownloadOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> download(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final BucketsArchiveOperationsDownloadOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDownload(harborId, bucketName, operationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
