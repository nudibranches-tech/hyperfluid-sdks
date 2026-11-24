// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AbortMultipartUploadRequest;
import cloud.hyperfluid.models.ArchiveExportRequest;
import cloud.hyperfluid.models.ArchiveImportRequest;
import cloud.hyperfluid.models.BucketArchiveOperation;
import cloud.hyperfluid.models.BucketCredentials;
import cloud.hyperfluid.models.BucketLifecycleResponse;
import cloud.hyperfluid.models.BucketObjectLockResponse;
import cloud.hyperfluid.models.BucketVersioningResponse;
import cloud.hyperfluid.models.CompleteMultipartUploadRequest;
import cloud.hyperfluid.models.CreateHfBucketRequest;
import cloud.hyperfluid.models.HfBucketDetail;
import cloud.hyperfluid.models.HfBucketView;
import cloud.hyperfluid.models.PatchHfBucketRequest;
import cloud.hyperfluid.models.PrepareArchiveImportRequest;
import cloud.hyperfluid.models.PrepareArchiveImportResponse;
import cloud.hyperfluid.models.SetBucketLifecycleRequest;
import cloud.hyperfluid.models.SetBucketObjectLockRequest;
import cloud.hyperfluid.models.SetBucketVersioningRequest;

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

    private final BucketsArchiveOperationsAsync archiveOperations;

    private final BucketsObjectsAsync objects;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BucketsAsync(Buckets sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.archiveOperations = new BucketsArchiveOperationsAsync(sync.archiveOperations());

        this.objects = new BucketsObjectsAsync(sync.objects());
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
     * The {@code archive_operations} operations.
     *
     * @return the operations
     */
    public BucketsArchiveOperationsAsync archiveOperations() {
        return archiveOperations;
    }

    /**
     * The {@code objects} operations.
     *
     * @return the operations
     */
    public BucketsObjectsAsync objects() {
        return objects;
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
     * Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned identity (<code>
     * PlatformS3Consumer::BucketCredentialsReveal</code>) holding the full data-plane verb set on
     * this ONE bucket, in place of the harbor-wide RGW tenant-owner key this replaced. Requires
     * <code>bucket:credentials_read</code> (Owner tier) — deliberately stricter than <code>
     * bucket:read</code>, which only gates metadata.
     *
     * <p>Idempotent, like the static secret it replaces: the identity and its key are ensured, not
     * recreated, so a repeat call returns the SAME credential until it is rotated or revoked.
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
     * Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned identity (<code>
     * PlatformS3Consumer::BucketCredentialsReveal</code>) holding the full data-plane verb set on
     * this ONE bucket, in place of the harbor-wide RGW tenant-owner key this replaced. Requires
     * <code>bucket:credentials_read</code> (Owner tier) — deliberately stricter than <code>
     * bucket:read</code>, which only gates metadata.
     *
     * <p>Idempotent, like the static secret it replaces: the identity and its key are ensured, not
     * recreated, so a repeat call returns the SAME credential until it is rotated or revoked.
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
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketLifecycleResponse> retrieveLifecycle(
            final UUID harborId, final String bucketName) {
        return retrieveLifecycle(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketLifecycleResponse> retrieveLifecycle(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveLifecycle(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * Replaces the bucket's lifecycle rules. A rule that deletes previous versions, or expires
     * anything on a locked bucket, also needs <code>bucket:protection_update</code>. The answer
     * comes once the backend holds the rules.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketLifecycleRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BucketLifecycleResponse> updateLifecycle(
            final UUID harborId,
            final String bucketName,
            final SetBucketLifecycleRequest setBucketLifecycleRequest) {
        return updateLifecycle(
                harborId, bucketName, setBucketLifecycleRequest, RequestOptions.none());
    }

    /**
     * Replaces the bucket's lifecycle rules. A rule that deletes previous versions, or expires
     * anything on a locked bucket, also needs <code>bucket:protection_update</code>. The answer
     * comes once the backend holds the rules.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketLifecycleRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketLifecycleResponse> updateLifecycle(
            final UUID harborId,
            final String bucketName,
            final SetBucketLifecycleRequest setBucketLifecycleRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateLifecycle(
                        harborId, bucketName, setBucketLifecycleRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Removes every lifecycle rule of the bucket. Allowed while the organization's storage is
     * frozen: removing a rule only keeps data. With the zone's lifecycle unavailable or the rules
     * refused, the setting is removed altogether, so the bucket's other changes stop waiting on it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketLifecycleResponse> deleteLifecycle(
            final UUID harborId, final String bucketName) {
        return deleteLifecycle(harborId, bucketName, RequestOptions.none());
    }

    /**
     * Removes every lifecycle rule of the bucket. Allowed while the organization's storage is
     * frozen: removing a rule only keeps data. With the zone's lifecycle unavailable or the rules
     * refused, the setting is removed altogether, so the bucket's other changes stop waiting on it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketLifecycleResponse> deleteLifecycle(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeDeleteLifecycle(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectLockResponse> retrieveObjectLock(
            final UUID harborId, final String bucketName) {
        return retrieveObjectLock(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectLockResponse> retrieveObjectLock(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveObjectLock(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * Sets or clears the default retention of a locked bucket. The lock itself cannot be removed:
     * there is no DELETE.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketObjectLockRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectLockResponse> updateObjectLock(
            final UUID harborId,
            final String bucketName,
            final SetBucketObjectLockRequest setBucketObjectLockRequest) {
        return updateObjectLock(
                harborId, bucketName, setBucketObjectLockRequest, RequestOptions.none());
    }

    /**
     * Sets or clears the default retention of a locked bucket. The lock itself cannot be removed:
     * there is no DELETE.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketObjectLockRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketObjectLockResponse> updateObjectLock(
            final UUID harborId,
            final String bucketName,
            final SetBucketObjectLockRequest setBucketObjectLockRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateObjectLock(
                        harborId, bucketName, setBucketObjectLockRequest, requestOptions)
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
    public CompletableFuture<Void> deleteTags(final UUID harborId, final String bucketName) {
        return deleteTags(harborId, bucketName, RequestOptions.none());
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
    public CompletableFuture<Void> deleteTags(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeDeleteTags(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BucketVersioningResponse> retrieveVersioning(
            final UUID harborId, final String bucketName) {
        return retrieveVersioning(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketVersioningResponse> retrieveVersioning(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveVersioning(harborId, bucketName, requestOptions).sendAsync();
    }

    /**
     * Enables or suspends versioning, or (<code>unset</code>) removes a versioning setting the
     * backend never held. The answer comes once the storage backend holds the new state, so the
     * returned status is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketVersioningRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BucketVersioningResponse> updateVersioning(
            final UUID harborId,
            final String bucketName,
            final SetBucketVersioningRequest setBucketVersioningRequest) {
        return updateVersioning(
                harborId, bucketName, setBucketVersioningRequest, RequestOptions.none());
    }

    /**
     * Enables or suspends versioning, or (<code>unset</code>) removes a versioning setting the
     * backend never held. The answer comes once the storage backend holds the new state, so the
     * returned status is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketVersioningRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BucketVersioningResponse> updateVersioning(
            final UUID harborId,
            final String bucketName,
            final SetBucketVersioningRequest setBucketVersioningRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateVersioning(
                        harborId, bucketName, setBucketVersioningRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code archive_operations} operations.
         *
         * @return the operations
         */
        public BucketsArchiveOperationsAsync.WithRawResponse archiveOperations() {
            return BucketsAsync.this.archiveOperations.withRawResponse();
        }

        /**
         * The {@code objects} operations.
         *
         * @return the operations
         */
        public BucketsObjectsAsync.WithRawResponse objects() {
            return BucketsAsync.this.objects.withRawResponse();
        }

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
         * Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned identity (<code>
         * PlatformS3Consumer::BucketCredentialsReveal</code>) holding the full data-plane verb set
         * on this ONE bucket, in place of the harbor-wide RGW tenant-owner key this replaced.
         * Requires <code>bucket:credentials_read</code> (Owner tier) — deliberately stricter than
         * <code>bucket:read</code>, which only gates metadata.
         *
         * <p>Idempotent, like the static secret it replaces: the identity and its key are ensured,
         * not recreated, so a repeat call returns the SAME credential until it is rotated or
         * revoked.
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
         * Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned identity (<code>
         * PlatformS3Consumer::BucketCredentialsReveal</code>) holding the full data-plane verb set
         * on this ONE bucket, in place of the harbor-wide RGW tenant-owner key this replaced.
         * Requires <code>bucket:credentials_read</code> (Owner tier) — deliberately stricter than
         * <code>bucket:read</code>, which only gates metadata.
         *
         * <p>Idempotent, like the static secret it replaces: the identity and its key are ensured,
         * not recreated, so a repeat call returns the SAME credential until it is rotated or
         * revoked.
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
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketLifecycleResponse>> retrieveLifecycle(
                final UUID harborId, final String bucketName) {
            return retrieveLifecycle(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketLifecycleResponse>> retrieveLifecycle(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveLifecycle(harborId, bucketName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Replaces the bucket's lifecycle rules. A rule that deletes previous versions, or expires
         * anything on a locked bucket, also needs <code>bucket:protection_update</code>. The answer
         * comes once the backend holds the rules.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketLifecycleRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketLifecycleResponse>> updateLifecycle(
                final UUID harborId,
                final String bucketName,
                final SetBucketLifecycleRequest setBucketLifecycleRequest) {
            return updateLifecycle(
                    harborId, bucketName, setBucketLifecycleRequest, RequestOptions.none());
        }

        /**
         * Replaces the bucket's lifecycle rules. A rule that deletes previous versions, or expires
         * anything on a locked bucket, also needs <code>bucket:protection_update</code>. The answer
         * comes once the backend holds the rules.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketLifecycleRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketLifecycleResponse>> updateLifecycle(
                final UUID harborId,
                final String bucketName,
                final SetBucketLifecycleRequest setBucketLifecycleRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateLifecycle(
                            harborId, bucketName, setBucketLifecycleRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Removes every lifecycle rule of the bucket. Allowed while the organization's storage is
         * frozen: removing a rule only keeps data. With the zone's lifecycle unavailable or the
         * rules refused, the setting is removed altogether, so the bucket's other changes stop
         * waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketLifecycleResponse>> deleteLifecycle(
                final UUID harborId, final String bucketName) {
            return deleteLifecycle(harborId, bucketName, RequestOptions.none());
        }

        /**
         * Removes every lifecycle rule of the bucket. Allowed while the organization's storage is
         * frozen: removing a rule only keeps data. With the zone's lifecycle unavailable or the
         * rules refused, the setting is removed altogether, so the bucket's other changes stop
         * waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketLifecycleResponse>> deleteLifecycle(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeDeleteLifecycle(harborId, bucketName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectLockResponse>> retrieveObjectLock(
                final UUID harborId, final String bucketName) {
            return retrieveObjectLock(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectLockResponse>> retrieveObjectLock(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveObjectLock(harborId, bucketName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Sets or clears the default retention of a locked bucket. The lock itself cannot be
         * removed: there is no DELETE.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketObjectLockRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectLockResponse>> updateObjectLock(
                final UUID harborId,
                final String bucketName,
                final SetBucketObjectLockRequest setBucketObjectLockRequest) {
            return updateObjectLock(
                    harborId, bucketName, setBucketObjectLockRequest, RequestOptions.none());
        }

        /**
         * Sets or clears the default retention of a locked bucket. The lock itself cannot be
         * removed: there is no DELETE.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketObjectLockRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketObjectLockResponse>> updateObjectLock(
                final UUID harborId,
                final String bucketName,
                final SetBucketObjectLockRequest setBucketObjectLockRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateObjectLock(
                            harborId, bucketName, setBucketObjectLockRequest, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> deleteTags(
                final UUID harborId, final String bucketName) {
            return deleteTags(harborId, bucketName, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> deleteTags(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeDeleteTags(harborId, bucketName, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketVersioningResponse>> retrieveVersioning(
                final UUID harborId, final String bucketName) {
            return retrieveVersioning(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketVersioningResponse>> retrieveVersioning(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveVersioning(harborId, bucketName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Enables or suspends versioning, or (<code>unset</code>) removes a versioning setting the
         * backend never held. The answer comes once the storage backend holds the new state, so the
         * returned status is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketVersioningRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketVersioningResponse>> updateVersioning(
                final UUID harborId,
                final String bucketName,
                final SetBucketVersioningRequest setBucketVersioningRequest) {
            return updateVersioning(
                    harborId, bucketName, setBucketVersioningRequest, RequestOptions.none());
        }

        /**
         * Enables or suspends versioning, or (<code>unset</code>) removes a versioning setting the
         * backend never held. The answer comes once the storage backend holds the new state, so the
         * returned status is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketVersioningRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BucketVersioningResponse>> updateVersioning(
                final UUID harborId,
                final String bucketName,
                final SetBucketVersioningRequest setBucketVersioningRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateVersioning(
                            harborId, bucketName, setBucketVersioningRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
