// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AbortMultipartUploadRequest;
import cloud.hyperfluid.models.ArchiveExportRequest;
import cloud.hyperfluid.models.ArchiveImportRequest;
import cloud.hyperfluid.models.BucketArchiveOperation;
import cloud.hyperfluid.models.BucketCredentials;
import cloud.hyperfluid.models.CompleteMultipartUploadRequest;
import cloud.hyperfluid.models.CreateHfBucketRequest;
import cloud.hyperfluid.models.HfBucketDetail;
import cloud.hyperfluid.models.HfBucketView;
import cloud.hyperfluid.models.PatchHfBucketRequest;
import cloud.hyperfluid.models.PrepareArchiveImportRequest;
import cloud.hyperfluid.models.PrepareArchiveImportResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code buckets} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Buckets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final BucketsArchiveOperations archiveOperations;

    private final BucketsObjects objects;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Buckets(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.archiveOperations = new BucketsArchiveOperations(client);

        this.objects = new BucketsObjects(client);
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
    public BucketsArchiveOperations archiveOperations() {
        return archiveOperations;
    }

    /**
     * The {@code objects} operations.
     *
     * @return the operations
     */
    public BucketsObjects objects() {
        return objects;
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<HfBucketView> list(final UUID harborId) {
        return list(harborId, BucketsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<HfBucketView> list(final UUID harborId, final BucketsListOptions options) {
        return list(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HfBucketView> list(final UUID harborId, final RequestOptions requestOptions) {
        return list(harborId, BucketsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HfBucketView> list(
            final UUID harborId,
            final BucketsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<HfBucketView>> exchangeList(
            final UUID harborId,
            final BucketsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<HfBucketView>>() {});
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfBucketRequest the request body
     * @return the response body
     */
    public HfBucketView create(
            final UUID harborId, final CreateHfBucketRequest createHfBucketRequest) {
        return create(harborId, createHfBucketRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfBucketRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfBucketView create(
            final UUID harborId,
            final CreateHfBucketRequest createHfBucketRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(harborId, createHfBucketRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfBucketView> exchangeCreate(
            final UUID harborId,
            final CreateHfBucketRequest createHfBucketRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createHfBucketRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .build();
        return client.call("POST", url)
                .json(createHfBucketRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(HfBucketView.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public HfBucketDetail retrieve(final UUID harborId, final String bucketName) {
        return retrieve(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfBucketDetail retrieve(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeRetrieve(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfBucketDetail> exchangeRetrieve(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(HfBucketDetail.class);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     */
    public void delete(final UUID harborId, final String bucketName) {
        delete(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        exchangeDelete(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param patchHfBucketRequest the request body
     * @return the response body
     */
    public HfBucketView update(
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
     * @return the response body
     */
    public HfBucketView update(
            final UUID harborId,
            final String bucketName,
            final PatchHfBucketRequest patchHfBucketRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(harborId, bucketName, patchHfBucketRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfBucketView> exchangeUpdate(
            final UUID harborId,
            final String bucketName,
            final PatchHfBucketRequest patchHfBucketRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(patchHfBucketRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .build();
        return client.call("PATCH", url)
                .json(patchHfBucketRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(HfBucketView.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param archiveExportRequest the request body
     * @return the response body
     */
    public BucketArchiveOperation archiveExport(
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
     * @return the response body
     */
    public BucketArchiveOperation archiveExport(
            final UUID harborId,
            final String bucketName,
            final ArchiveExportRequest archiveExportRequest,
            final RequestOptions requestOptions) {
        return exchangeArchiveExport(harborId, bucketName, archiveExportRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BucketArchiveOperation> exchangeArchiveExport(
            final UUID harborId,
            final String bucketName,
            final ArchiveExportRequest archiveExportRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(archiveExportRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("archive-export")
                        .build();
        return client.call("POST", url)
                .json(archiveExportRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(BucketArchiveOperation.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param archiveImportRequest the request body
     * @return the response body
     */
    public BucketArchiveOperation archiveImport(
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
     * @return the response body
     */
    public BucketArchiveOperation archiveImport(
            final UUID harborId,
            final String bucketName,
            final ArchiveImportRequest archiveImportRequest,
            final RequestOptions requestOptions) {
        return exchangeArchiveImport(harborId, bucketName, archiveImportRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BucketArchiveOperation> exchangeArchiveImport(
            final UUID harborId,
            final String bucketName,
            final ArchiveImportRequest archiveImportRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(archiveImportRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("archive-import")
                        .build();
        return client.call("POST", url)
                .json(archiveImportRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(BucketArchiveOperation.class);
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param abortMultipartUploadRequest the request body
     */
    public void archiveImportAbortMultipart(
            final UUID harborId,
            final String bucketName,
            final AbortMultipartUploadRequest abortMultipartUploadRequest) {
        archiveImportAbortMultipart(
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
     */
    public void archiveImportAbortMultipart(
            final UUID harborId,
            final String bucketName,
            final AbortMultipartUploadRequest abortMultipartUploadRequest,
            final RequestOptions requestOptions) {
        exchangeArchiveImportAbortMultipart(
                        harborId, bucketName, abortMultipartUploadRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeArchiveImportAbortMultipart(
            final UUID harborId,
            final String bucketName,
            final AbortMultipartUploadRequest abortMultipartUploadRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(abortMultipartUploadRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("archive-import/abort-multipart")
                        .build();
        return client.call("POST", url)
                .json(abortMultipartUploadRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param completeMultipartUploadRequest the request body
     */
    public void archiveImportCompleteMultipart(
            final UUID harborId,
            final String bucketName,
            final CompleteMultipartUploadRequest completeMultipartUploadRequest) {
        archiveImportCompleteMultipart(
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
     */
    public void archiveImportCompleteMultipart(
            final UUID harborId,
            final String bucketName,
            final CompleteMultipartUploadRequest completeMultipartUploadRequest,
            final RequestOptions requestOptions) {
        exchangeArchiveImportCompleteMultipart(
                        harborId, bucketName, completeMultipartUploadRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeArchiveImportCompleteMultipart(
            final UUID harborId,
            final String bucketName,
            final CompleteMultipartUploadRequest completeMultipartUploadRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(completeMultipartUploadRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("archive-import/complete-multipart")
                        .build();
        return client.call("POST", url)
                .json(completeMultipartUploadRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param prepareArchiveImportRequest the request body
     * @return the response body
     */
    public PrepareArchiveImportResponse archiveImportPrepare(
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
     * @return the response body
     */
    public PrepareArchiveImportResponse archiveImportPrepare(
            final UUID harborId,
            final String bucketName,
            final PrepareArchiveImportRequest prepareArchiveImportRequest,
            final RequestOptions requestOptions) {
        return exchangeArchiveImportPrepare(
                        harborId, bucketName, prepareArchiveImportRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PrepareArchiveImportResponse> exchangeArchiveImportPrepare(
            final UUID harborId,
            final String bucketName,
            final PrepareArchiveImportRequest prepareArchiveImportRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(prepareArchiveImportRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("archive-import/prepare")
                        .build();
        return client.call("POST", url)
                .json(prepareArchiveImportRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(PrepareArchiveImportResponse.class);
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
     * @return the response body
     */
    public BucketCredentials listCredentials(final UUID harborId, final String bucketName) {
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
     * @return the response body
     */
    public BucketCredentials listCredentials(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeListCredentials(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketCredentials> exchangeListCredentials(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("credentials")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(BucketCredentials.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code archive_operations} operations.
         *
         * @return the operations
         */
        public BucketsArchiveOperations.WithRawResponse archiveOperations() {
            return Buckets.this.archiveOperations.withRawResponse();
        }

        /**
         * The {@code objects} operations.
         *
         * @return the operations
         */
        public BucketsObjects.WithRawResponse objects() {
            return Buckets.this.objects.withRawResponse();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<HfBucketView>> list(final UUID harborId) {
            return list(harborId, BucketsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<HfBucketView>> list(
                final UUID harborId, final BucketsListOptions options) {
            return list(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HfBucketView>> list(
                final UUID harborId, final RequestOptions requestOptions) {
            return list(harborId, BucketsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HfBucketView>> list(
                final UUID harborId,
                final BucketsListOptions options,
                final RequestOptions requestOptions) {
            return Buckets.this.exchangeList(harborId, options, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfBucketRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HfBucketView> create(
                final UUID harborId, final CreateHfBucketRequest createHfBucketRequest) {
            return create(harborId, createHfBucketRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfBucketRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfBucketView> create(
                final UUID harborId,
                final CreateHfBucketRequest createHfBucketRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeCreate(harborId, createHfBucketRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HfBucketDetail> retrieve(final UUID harborId, final String bucketName) {
            return retrieve(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfBucketDetail> retrieve(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this.exchangeRetrieve(harborId, bucketName, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID harborId, final String bucketName) {
            return delete(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this.exchangeDelete(harborId, bucketName, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param patchHfBucketRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HfBucketView> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<HfBucketView> update(
                final UUID harborId,
                final String bucketName,
                final PatchHfBucketRequest patchHfBucketRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeUpdate(harborId, bucketName, patchHfBucketRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param archiveExportRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> archiveExport(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> archiveExport(
                final UUID harborId,
                final String bucketName,
                final ArchiveExportRequest archiveExportRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveExport(
                            harborId, bucketName, archiveExportRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param archiveImportRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> archiveImport(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> archiveImport(
                final UUID harborId,
                final String bucketName,
                final ArchiveImportRequest archiveImportRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveImport(
                            harborId, bucketName, archiveImportRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param abortMultipartUploadRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> archiveImportAbortMultipart(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> archiveImportAbortMultipart(
                final UUID harborId,
                final String bucketName,
                final AbortMultipartUploadRequest abortMultipartUploadRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveImportAbortMultipart(
                            harborId, bucketName, abortMultipartUploadRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param completeMultipartUploadRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> archiveImportCompleteMultipart(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> archiveImportCompleteMultipart(
                final UUID harborId,
                final String bucketName,
                final CompleteMultipartUploadRequest completeMultipartUploadRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveImportCompleteMultipart(
                            harborId, bucketName, completeMultipartUploadRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param prepareArchiveImportRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PrepareArchiveImportResponse> archiveImportPrepare(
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
         * @return the status, headers and body
         */
        public ApiResponse<PrepareArchiveImportResponse> archiveImportPrepare(
                final UUID harborId,
                final String bucketName,
                final PrepareArchiveImportRequest prepareArchiveImportRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveImportPrepare(
                            harborId, bucketName, prepareArchiveImportRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketCredentials> listCredentials(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketCredentials> listCredentials(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeListCredentials(harborId, bucketName, requestOptions)
                    .sendRaw();
        }
    }
}
