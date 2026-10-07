// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AbortMultipartUploadRequest;
import cloud.hyperfluid.models.ArchiveDownloadResponse;
import cloud.hyperfluid.models.ArchiveExportRequest;
import cloud.hyperfluid.models.ArchiveImportRequest;
import cloud.hyperfluid.models.BucketArchiveOperation;
import cloud.hyperfluid.models.BucketCredentials;
import cloud.hyperfluid.models.BucketObjectListing;
import cloud.hyperfluid.models.CompleteMultipartUploadRequest;
import cloud.hyperfluid.models.CreateHfBucketRequest;
import cloud.hyperfluid.models.HfBucketDetail;
import cloud.hyperfluid.models.HfBucketView;
import cloud.hyperfluid.models.PatchHfBucketRequest;
import cloud.hyperfluid.models.PrepareArchiveImportRequest;
import cloud.hyperfluid.models.PrepareArchiveImportResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code buckets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BucketsAsync {
    private final Buckets sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BucketsAsync(Buckets sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<HfBucketView>> list(final UUID harborId) {
        return list(harborId, BucketsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<HfBucketView>> list(
            final UUID harborId, final BucketsListOptions options) {
        return list(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HfBucketView>> list(
            final UUID harborId, final RequestOptions requestOptions) {
        return list(harborId, BucketsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HfBucketView>> list(
            final UUID harborId,
            final BucketsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfBucketRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HfBucketView> create(
            final UUID harborId, final CreateHfBucketRequest createHfBucketRequest) {
        return create(harborId, createHfBucketRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfBucketRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfBucketView> create(
            final UUID harborId,
            final CreateHfBucketRequest createHfBucketRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(harborId, createHfBucketRequest, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HfBucketDetail> retrieve(
            final UUID harborId, final String bucketName) {
        return retrieve(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfBucketDetail> retrieve(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID harborId, final String bucketName) {
        return delete(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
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

    /**
     * {@code PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param patchHfBucketRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HfBucketView> update(
            final UUID harborId,
            final String bucketName,
            final PatchHfBucketRequest patchHfBucketRequest) {
        return update(harborId, bucketName, patchHfBucketRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param patchHfBucketRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfBucketView> update(
            final UUID harborId,
            final String bucketName,
            final PatchHfBucketRequest patchHfBucketRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(harborId, bucketName, patchHfBucketRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param archiveExportRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BucketArchiveOperation> archiveExport(
            final UUID harborId,
            final String bucketName,
            final ArchiveExportRequest archiveExportRequest) {
        return archiveExport(harborId, bucketName, archiveExportRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param archiveExportRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketArchiveOperation> archiveExport(
            final UUID harborId,
            final String bucketName,
            final ArchiveExportRequest archiveExportRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeArchiveExport(
                        harborId, bucketName, archiveExportRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param archiveImportRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BucketArchiveOperation> archiveImport(
            final UUID harborId,
            final String bucketName,
            final ArchiveImportRequest archiveImportRequest) {
        return archiveImport(harborId, bucketName, archiveImportRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param archiveImportRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketArchiveOperation> archiveImport(
            final UUID harborId,
            final String bucketName,
            final ArchiveImportRequest archiveImportRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeArchiveImport(
                        harborId, bucketName, archiveImportRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param abortMultipartUploadRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> archiveImportAbortMultipart(
            final UUID harborId,
            final String bucketName,
            final AbortMultipartUploadRequest abortMultipartUploadRequest) {
        return archiveImportAbortMultipart(
                harborId, bucketName, abortMultipartUploadRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param abortMultipartUploadRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> archiveImportAbortMultipart(
            final UUID harborId,
            final String bucketName,
            final AbortMultipartUploadRequest abortMultipartUploadRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeArchiveImportAbortMultipart(
                        harborId, bucketName, abortMultipartUploadRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param completeMultipartUploadRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> archiveImportCompleteMultipart(
            final UUID harborId,
            final String bucketName,
            final CompleteMultipartUploadRequest completeMultipartUploadRequest) {
        return archiveImportCompleteMultipart(
                harborId, bucketName, completeMultipartUploadRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param completeMultipartUploadRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> archiveImportCompleteMultipart(
            final UUID harborId,
            final String bucketName,
            final CompleteMultipartUploadRequest completeMultipartUploadRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeArchiveImportCompleteMultipart(
                        harborId, bucketName, completeMultipartUploadRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param prepareArchiveImportRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PrepareArchiveImportResponse> archiveImportPrepare(
            final UUID harborId,
            final String bucketName,
            final PrepareArchiveImportRequest prepareArchiveImportRequest) {
        return archiveImportPrepare(
                harborId, bucketName, prepareArchiveImportRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param prepareArchiveImportRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PrepareArchiveImportResponse> archiveImportPrepare(
            final UUID harborId,
            final String bucketName,
            final PrepareArchiveImportRequest prepareArchiveImportRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeArchiveImportPrepare(
                        harborId, bucketName, prepareArchiveImportRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<BucketArchiveOperation>> archiveOperations(
            final UUID harborId, final String bucketName) {
        return archiveOperations(
                harborId,
                bucketName,
                BucketsArchiveOperationsOptions.none(),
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
    public CompletableFuture<List<BucketArchiveOperation>> archiveOperations(
            final UUID harborId,
            final String bucketName,
            final BucketsArchiveOperationsOptions options) {
        return archiveOperations(harborId, bucketName, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<BucketArchiveOperation>> archiveOperations(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return archiveOperations(
                harborId, bucketName, BucketsArchiveOperationsOptions.none(), requestOptions);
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
    public CompletableFuture<List<BucketArchiveOperation>> archiveOperations(
            final UUID harborId,
            final String bucketName,
            final BucketsArchiveOperationsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchiveOperations(harborId, bucketName, options, requestOptions)
                .sendAsync();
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
    public CompletableFuture<BucketArchiveOperation> retrieveArchiveOperation(
            final UUID harborId, final String bucketName, final UUID operationId) {
        return retrieveArchiveOperation(harborId, bucketName, operationId, RequestOptions.none());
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
    public CompletableFuture<BucketArchiveOperation> retrieveArchiveOperation(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveArchiveOperation(
                        harborId, bucketName, operationId, requestOptions)
                .sendAsync();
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
    public CompletableFuture<ArchiveDownloadResponse> downloadArchiveOperation(
            final UUID harborId, final String bucketName, final UUID operationId) {
        return downloadArchiveOperation(
                harborId,
                bucketName,
                operationId,
                BucketsDownloadArchiveOperationOptions.none(),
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
    public CompletableFuture<ArchiveDownloadResponse> downloadArchiveOperation(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final BucketsDownloadArchiveOperationOptions options) {
        return downloadArchiveOperation(
                harborId, bucketName, operationId, options, RequestOptions.none());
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
    public CompletableFuture<ArchiveDownloadResponse> downloadArchiveOperation(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final RequestOptions requestOptions) {
        return downloadArchiveOperation(
                harborId,
                bucketName,
                operationId,
                BucketsDownloadArchiveOperationOptions.none(),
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
    public CompletableFuture<ArchiveDownloadResponse> downloadArchiveOperation(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final BucketsDownloadArchiveOperationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDownloadArchiveOperation(
                        harborId, bucketName, operationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Returns the harbor RGW **tenant-owner** access/secret key (<code>s3:*</code> on every bucket
     * in the tenant, not just this one). Requires <code>bucket:credentials_read</code> (Owner tier)
     * — deliberately stricter than <code>bucket:read</code>, which only gates metadata.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketCredentials> listCredentials(
            final UUID harborId, final String bucketName) {
        return listCredentials(harborId, bucketName, RequestOptions.none());
    }

    /**
     * Returns the harbor RGW **tenant-owner** access/secret key (<code>s3:*</code> on every bucket
     * in the tenant, not just this one). Requires <code>bucket:credentials_read</code> (Owner tier)
     * — deliberately stricter than <code>bucket:read</code>, which only gates metadata.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketCredentials> listCredentials(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeListCredentials(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> listObjects(
            final UUID harborId, final String bucketName) {
        return listObjects(
                harborId, bucketName, BucketsListObjectsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> listObjects(
            final UUID harborId, final String bucketName, final BucketsListObjectsOptions options) {
        return listObjects(harborId, bucketName, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectListing> listObjects(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return listObjects(harborId, bucketName, BucketsListObjectsOptions.none(), requestOptions);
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
    public CompletableFuture<BucketObjectListing> listObjects(
            final UUID harborId,
            final String bucketName,
            final BucketsListObjectsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListObjects(harborId, bucketName, options, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteObjects(
            final UUID harborId, final String bucketName, final String key) {
        return deleteObjects(harborId, bucketName, key, RequestOptions.none());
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
    public CompletableFuture<Void> deleteObjects(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteObjects(harborId, bucketName, key, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadObject(
            final UUID harborId, final String bucketName, final String key) {
        return downloadObject(harborId, bucketName, key, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadObject(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeDownloadObject(harborId, bucketName, key, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> uploadObject(
            final UUID harborId, final String bucketName, final String key) {
        return uploadObject(harborId, bucketName, key, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> uploadObject(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeUploadObject(harborId, bucketName, key, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfBucketView>>> list(final UUID harborId) {
            return list(harborId, BucketsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfBucketView>>> list(
                final UUID harborId, final BucketsListOptions options) {
            return list(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfBucketView>>> list(
                final UUID harborId, final RequestOptions requestOptions) {
            return list(harborId, BucketsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfBucketView>>> list(
                final UUID harborId,
                final BucketsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfBucketRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfBucketView>> create(
                final UUID harborId, final CreateHfBucketRequest createHfBucketRequest) {
            return create(harborId, createHfBucketRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfBucketRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfBucketView>> create(
                final UUID harborId,
                final CreateHfBucketRequest createHfBucketRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(harborId, createHfBucketRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfBucketDetail>> retrieve(
                final UUID harborId, final String bucketName) {
            return retrieve(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfBucketDetail>> retrieve(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(harborId, bucketName, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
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
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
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

        /**
         * {@code PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param patchHfBucketRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfBucketView>> update(
                final UUID harborId,
                final String bucketName,
                final PatchHfBucketRequest patchHfBucketRequest) {
            return update(harborId, bucketName, patchHfBucketRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param patchHfBucketRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfBucketView>> update(
                final UUID harborId,
                final String bucketName,
                final PatchHfBucketRequest patchHfBucketRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(harborId, bucketName, patchHfBucketRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param archiveExportRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> archiveExport(
                final UUID harborId,
                final String bucketName,
                final ArchiveExportRequest archiveExportRequest) {
            return archiveExport(harborId, bucketName, archiveExportRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param archiveExportRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> archiveExport(
                final UUID harborId,
                final String bucketName,
                final ArchiveExportRequest archiveExportRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeArchiveExport(
                            harborId, bucketName, archiveExportRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param archiveImportRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> archiveImport(
                final UUID harborId,
                final String bucketName,
                final ArchiveImportRequest archiveImportRequest) {
            return archiveImport(harborId, bucketName, archiveImportRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param archiveImportRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> archiveImport(
                final UUID harborId,
                final String bucketName,
                final ArchiveImportRequest archiveImportRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeArchiveImport(
                            harborId, bucketName, archiveImportRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param abortMultipartUploadRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> archiveImportAbortMultipart(
                final UUID harborId,
                final String bucketName,
                final AbortMultipartUploadRequest abortMultipartUploadRequest) {
            return archiveImportAbortMultipart(
                    harborId, bucketName, abortMultipartUploadRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param abortMultipartUploadRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> archiveImportAbortMultipart(
                final UUID harborId,
                final String bucketName,
                final AbortMultipartUploadRequest abortMultipartUploadRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeArchiveImportAbortMultipart(
                            harborId, bucketName, abortMultipartUploadRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param completeMultipartUploadRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> archiveImportCompleteMultipart(
                final UUID harborId,
                final String bucketName,
                final CompleteMultipartUploadRequest completeMultipartUploadRequest) {
            return archiveImportCompleteMultipart(
                    harborId, bucketName, completeMultipartUploadRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param completeMultipartUploadRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> archiveImportCompleteMultipart(
                final UUID harborId,
                final String bucketName,
                final CompleteMultipartUploadRequest completeMultipartUploadRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeArchiveImportCompleteMultipart(
                            harborId, bucketName, completeMultipartUploadRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param prepareArchiveImportRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrepareArchiveImportResponse>> archiveImportPrepare(
                final UUID harborId,
                final String bucketName,
                final PrepareArchiveImportRequest prepareArchiveImportRequest) {
            return archiveImportPrepare(
                    harborId, bucketName, prepareArchiveImportRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param prepareArchiveImportRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrepareArchiveImportResponse>> archiveImportPrepare(
                final UUID harborId,
                final String bucketName,
                final PrepareArchiveImportRequest prepareArchiveImportRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeArchiveImportPrepare(
                            harborId, bucketName, prepareArchiveImportRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> archiveOperations(
                final UUID harborId, final String bucketName) {
            return archiveOperations(
                    harborId,
                    bucketName,
                    BucketsArchiveOperationsOptions.none(),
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
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> archiveOperations(
                final UUID harborId,
                final String bucketName,
                final BucketsArchiveOperationsOptions options) {
            return archiveOperations(harborId, bucketName, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> archiveOperations(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return archiveOperations(
                    harborId, bucketName, BucketsArchiveOperationsOptions.none(), requestOptions);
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
        public CompletableFuture<ApiResponse<List<BucketArchiveOperation>>> archiveOperations(
                final UUID harborId,
                final String bucketName,
                final BucketsArchiveOperationsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchiveOperations(harborId, bucketName, options, requestOptions)
                    .sendRawAsync();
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
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> retrieveArchiveOperation(
                final UUID harborId, final String bucketName, final UUID operationId) {
            return retrieveArchiveOperation(
                    harborId, bucketName, operationId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<BucketArchiveOperation>> retrieveArchiveOperation(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveArchiveOperation(
                            harborId, bucketName, operationId, requestOptions)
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
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> downloadArchiveOperation(
                final UUID harborId, final String bucketName, final UUID operationId) {
            return downloadArchiveOperation(
                    harborId,
                    bucketName,
                    operationId,
                    BucketsDownloadArchiveOperationOptions.none(),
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
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> downloadArchiveOperation(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final BucketsDownloadArchiveOperationOptions options) {
            return downloadArchiveOperation(
                    harborId, bucketName, operationId, options, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> downloadArchiveOperation(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final RequestOptions requestOptions) {
            return downloadArchiveOperation(
                    harborId,
                    bucketName,
                    operationId,
                    BucketsDownloadArchiveOperationOptions.none(),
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
        public CompletableFuture<ApiResponse<ArchiveDownloadResponse>> downloadArchiveOperation(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final BucketsDownloadArchiveOperationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadArchiveOperation(
                            harborId, bucketName, operationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Returns the harbor RGW **tenant-owner** access/secret key (<code>s3:*</code> on every
         * bucket in the tenant, not just this one). Requires <code>bucket:credentials_read</code>
         * (Owner tier) — deliberately stricter than <code>bucket:read</code>, which only gates
         * metadata.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketCredentials>> listCredentials(
                final UUID harborId, final String bucketName) {
            return listCredentials(harborId, bucketName, RequestOptions.none());
        }

        /**
         * Returns the harbor RGW **tenant-owner** access/secret key (<code>s3:*</code> on every
         * bucket in the tenant, not just this one). Requires <code>bucket:credentials_read</code>
         * (Owner tier) — deliberately stricter than <code>bucket:read</code>, which only gates
         * metadata.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketCredentials>> listCredentials(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeListCredentials(harborId, bucketName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> listObjects(
                final UUID harborId, final String bucketName) {
            return listObjects(
                    harborId, bucketName, BucketsListObjectsOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> listObjects(
                final UUID harborId,
                final String bucketName,
                final BucketsListObjectsOptions options) {
            return listObjects(harborId, bucketName, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectListing>> listObjects(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return listObjects(
                    harborId, bucketName, BucketsListObjectsOptions.none(), requestOptions);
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
        public CompletableFuture<ApiResponse<BucketObjectListing>> listObjects(
                final UUID harborId,
                final String bucketName,
                final BucketsListObjectsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListObjects(harborId, bucketName, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteObjects(
                final UUID harborId, final String bucketName, final String key) {
            return deleteObjects(harborId, bucketName, key, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> deleteObjects(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteObjects(harborId, bucketName, key, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadObject(
                final UUID harborId, final String bucketName, final String key) {
            return downloadObject(harborId, bucketName, key, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadObject(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadObject(harborId, bucketName, key, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> uploadObject(
                final UUID harborId, final String bucketName, final String key) {
            return uploadObject(harborId, bucketName, key, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> uploadObject(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeUploadObject(harborId, bucketName, key, requestOptions)
                    .sendRawAsync();
        }
    }
}
