// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AbortMultipartUploadRequest;
import cloud.hyperfluid.models.ArchiveExportRequest;
import cloud.hyperfluid.models.ArchiveImportRequest;
import cloud.hyperfluid.models.ArchivePartUrls;
import cloud.hyperfluid.models.ArchiveTransitInfo;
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
import cloud.hyperfluid.models.SignArchivePartUrlsRequest;
import cloud.hyperfluid.models.TransferObjectsRequest;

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

    private final BucketsTags tags;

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

        this.tags = new BucketsTags(client);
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
     * The {@code tags} operations.
     *
     * @return the operations
     */
    public BucketsTags tags() {
        return tags;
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
        delete(harborId, bucketName, BucketsDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     */
    public void delete(
            final UUID harborId, final String bucketName, final BucketsDeleteOptions options) {
        delete(harborId, bucketName, options, RequestOptions.none());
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
        delete(harborId, bucketName, BucketsDeleteOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID harborId,
            final String bucketName,
            final BucketsDeleteOptions options,
            final RequestOptions requestOptions) {
        exchangeDelete(harborId, bucketName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID harborId,
            final String bucketName,
            final BucketsDeleteOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName));
        Boolean value1 = options.deleteContents().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("delete_contents", Utils.serializeQueryParam(value1));
        }
        return client.call("DELETE", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "500",
                        "503")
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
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
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429")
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
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "413",
                        "429")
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "413")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Sign parts of a transit upload again. A part URL lives 15 minutes, so an upload that lasts
     * longer asks for the next ones as it goes: the caller is authorized anew each time, on their
     * own open reservation, and every URL still signs the length the size declared at prepare gives
     * it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param signArchivePartUrlsRequest the request body
     * @return the response body
     */
    public ArchivePartUrls archiveImportPartUrls(
            final UUID harborId,
            final String bucketName,
            final SignArchivePartUrlsRequest signArchivePartUrlsRequest) {
        return archiveImportPartUrls(
                harborId, bucketName, signArchivePartUrlsRequest, RequestOptions.none());
    }

    /**
     * Sign parts of a transit upload again. A part URL lives 15 minutes, so an upload that lasts
     * longer asks for the next ones as it goes: the caller is authorized anew each time, on their
     * own open reservation, and every URL still signs the length the size declared at prepare gives
     * it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param signArchivePartUrlsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArchivePartUrls archiveImportPartUrls(
            final UUID harborId,
            final String bucketName,
            final SignArchivePartUrlsRequest signArchivePartUrlsRequest,
            final RequestOptions requestOptions) {
        return exchangeArchiveImportPartUrls(
                        harborId, bucketName, signArchivePartUrlsRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ArchivePartUrls> exchangeArchiveImportPartUrls(
            final UUID harborId,
            final String bucketName,
            final SignArchivePartUrlsRequest signArchivePartUrlsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(signArchivePartUrlsRequest, "body");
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
                        .addPathSegments("archive-import/part-urls")
                        .build();
        return client.call("POST", url)
                .json(signArchivePartUrlsRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(ArchivePartUrls.class);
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
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "413",
                        "429")
                .options(requestOptions)
                .returning(PrepareArchiveImportResponse.class);
    }

    /**
     * Release a transit upload reservation whose upload or import failed, by the <code>
     * upload_operation_id</code> prepare returned: the creator's slot is free at once rather than
     * two hours later, and what was uploaded is removed.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param uploadOperationId the {@code upload_operation_id} path parameter
     */
    public void deleteArchiveImportUpload(
            final UUID harborId, final String bucketName, final UUID uploadOperationId) {
        deleteArchiveImportUpload(harborId, bucketName, uploadOperationId, RequestOptions.none());
    }

    /**
     * Release a transit upload reservation whose upload or import failed, by the <code>
     * upload_operation_id</code> prepare returned: the creator's slot is free at once rather than
     * two hours later, and what was uploaded is removed.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param uploadOperationId the {@code upload_operation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteArchiveImportUpload(
            final UUID harborId,
            final String bucketName,
            final UUID uploadOperationId,
            final RequestOptions requestOptions) {
        exchangeDeleteArchiveImportUpload(harborId, bucketName, uploadOperationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteArchiveImportUpload(
            final UUID harborId,
            final String bucketName,
            final UUID uploadOperationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(uploadOperationId, "upload_operation_id");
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
                        .addPathSegments("archive-import/uploads")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "upload_operation_id",
                                        Utils.encodePathParam(
                                                "upload_operation_id",
                                                uploadOperationId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public ArchiveTransitInfo archiveTransit(final UUID harborId, final String bucketName) {
        return archiveTransit(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArchiveTransitInfo archiveTransit(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeArchiveTransit(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArchiveTransitInfo> exchangeArchiveTransit(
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
                        .addPathSegments("archive-transit")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ArchiveTransitInfo.class);
    }

    /**
     * Returns an S3 key that reads and writes this one bucket. Requires <code>
     * bucket:credentials_read</code> (Owner tier), not only <code>bucket:read</code>.
     *
     * <p>Idempotent: a repeat call returns the same credential until it is rotated or revoked.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketCredentials listCredentials(final UUID harborId, final String bucketName) {
        return listCredentials(harborId, bucketName, RequestOptions.none());
    }

    /**
     * Returns an S3 key that reads and writes this one bucket. Requires <code>
     * bucket:credentials_read</code> (Owner tier), not only <code>bucket:read</code>.
     *
     * <p>Idempotent: a repeat call returns the same credential until it is rotated or revoked.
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

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketLifecycleResponse retrieveLifecycle(final UUID harborId, final String bucketName) {
        return retrieveLifecycle(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BucketLifecycleResponse retrieveLifecycle(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeRetrieveLifecycle(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketLifecycleResponse> exchangeRetrieveLifecycle(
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
                        .addPathSegments("lifecycle")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BucketLifecycleResponse.class);
    }

    /**
     * Replaces the bucket's lifecycle rules. A rule that deletes previous versions, or expires
     * anything on a locked bucket, also needs <code>bucket:protection_update</code>. The answer
     * comes once the backend holds the rules.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketLifecycleRequest the request body
     * @return the response body
     */
    public BucketLifecycleResponse updateLifecycle(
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
     * @return the response body
     */
    public BucketLifecycleResponse updateLifecycle(
            final UUID harborId,
            final String bucketName,
            final SetBucketLifecycleRequest setBucketLifecycleRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateLifecycle(
                        harborId, bucketName, setBucketLifecycleRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BucketLifecycleResponse> exchangeUpdateLifecycle(
            final UUID harborId,
            final String bucketName,
            final SetBucketLifecycleRequest setBucketLifecycleRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(setBucketLifecycleRequest, "body");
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
                        .addPathSegments("lifecycle")
                        .build();
        return client.call("PUT", url)
                .json(setBucketLifecycleRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(BucketLifecycleResponse.class);
    }

    /**
     * Removes every lifecycle rule of the bucket. Allowed while the organization's storage is
     * frozen: removing a rule only keeps data. With the zone's lifecycle unavailable or the rules
     * refused, the setting is removed altogether, so the bucket's other changes stop waiting on it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketLifecycleResponse deleteLifecycle(final UUID harborId, final String bucketName) {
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
     * @return the response body
     */
    public BucketLifecycleResponse deleteLifecycle(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeDeleteLifecycle(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketLifecycleResponse> exchangeDeleteLifecycle(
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
                        .addPathSegments("lifecycle")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(BucketLifecycleResponse.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketObjectLockResponse retrieveObjectLock(
            final UUID harborId, final String bucketName) {
        return retrieveObjectLock(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BucketObjectLockResponse retrieveObjectLock(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeRetrieveObjectLock(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketObjectLockResponse> exchangeRetrieveObjectLock(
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
                        .addPathSegments("object-lock")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BucketObjectLockResponse.class);
    }

    /**
     * Sets or clears the default retention of a locked bucket. The lock itself cannot be removed:
     * there is no DELETE.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketObjectLockRequest the request body
     * @return the response body
     */
    public BucketObjectLockResponse updateObjectLock(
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
     * @return the response body
     */
    public BucketObjectLockResponse updateObjectLock(
            final UUID harborId,
            final String bucketName,
            final SetBucketObjectLockRequest setBucketObjectLockRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateObjectLock(
                        harborId, bucketName, setBucketObjectLockRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BucketObjectLockResponse> exchangeUpdateObjectLock(
            final UUID harborId,
            final String bucketName,
            final SetBucketObjectLockRequest setBucketObjectLockRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(setBucketObjectLockRequest, "body");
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
                        .addPathSegments("object-lock")
                        .build();
        return client.call("PUT", url)
                .json(setBucketObjectLockRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(BucketObjectLockResponse.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param transferObjectsRequest the request body
     * @return the response body
     */
    public BucketArchiveOperation createObjectTransfer(
            final UUID harborId,
            final String bucketName,
            final TransferObjectsRequest transferObjectsRequest) {
        return createObjectTransfer(
                harborId, bucketName, transferObjectsRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param transferObjectsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BucketArchiveOperation createObjectTransfer(
            final UUID harborId,
            final String bucketName,
            final TransferObjectsRequest transferObjectsRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateObjectTransfer(
                        harborId, bucketName, transferObjectsRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BucketArchiveOperation> exchangeCreateObjectTransfer(
            final UUID harborId,
            final String bucketName,
            final TransferObjectsRequest transferObjectsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(transferObjectsRequest, "body");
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
                        .addPathSegments("object-transfers")
                        .build();
        return client.call("POST", url)
                .json(transferObjectsRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "429")
                .options(requestOptions)
                .returning(BucketArchiveOperation.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketVersioningResponse retrieveVersioning(
            final UUID harborId, final String bucketName) {
        return retrieveVersioning(harborId, bucketName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BucketVersioningResponse retrieveVersioning(
            final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
        return exchangeRetrieveVersioning(harborId, bucketName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketVersioningResponse> exchangeRetrieveVersioning(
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
                        .addPathSegments("versioning")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BucketVersioningResponse.class);
    }

    /**
     * Enables or suspends versioning, or (<code>unset</code>) removes a versioning setting the
     * backend never held. The answer comes once the storage backend holds the new state, so the
     * returned status is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketVersioningRequest the request body
     * @return the response body
     */
    public BucketVersioningResponse updateVersioning(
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
     * @return the response body
     */
    public BucketVersioningResponse updateVersioning(
            final UUID harborId,
            final String bucketName,
            final SetBucketVersioningRequest setBucketVersioningRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateVersioning(
                        harborId, bucketName, setBucketVersioningRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BucketVersioningResponse> exchangeUpdateVersioning(
            final UUID harborId,
            final String bucketName,
            final SetBucketVersioningRequest setBucketVersioningRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(setBucketVersioningRequest, "body");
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
                        .addPathSegments("versioning")
                        .build();
        return client.call("PUT", url)
                .json(setBucketVersioningRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(BucketVersioningResponse.class);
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
         * The {@code tags} operations.
         *
         * @return the operations
         */
        public BucketsTags.WithRawResponse tags() {
            return Buckets.this.tags.withRawResponse();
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
            return delete(harborId, bucketName, BucketsDeleteOptions.none(), RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId, final String bucketName, final BucketsDeleteOptions options) {
            return delete(harborId, bucketName, options, RequestOptions.none());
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
            return delete(harborId, bucketName, BucketsDeleteOptions.none(), requestOptions);
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId,
                final String bucketName,
                final BucketsDeleteOptions options,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeDelete(harborId, bucketName, options, requestOptions)
                    .sendRaw();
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
         * Sign parts of a transit upload again. A part URL lives 15 minutes, so an upload that
         * lasts longer asks for the next ones as it goes: the caller is authorized anew each time,
         * on their own open reservation, and every URL still signs the length the size declared at
         * prepare gives it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param signArchivePartUrlsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ArchivePartUrls> archiveImportPartUrls(
                final UUID harborId,
                final String bucketName,
                final SignArchivePartUrlsRequest signArchivePartUrlsRequest) {
            return archiveImportPartUrls(
                    harborId, bucketName, signArchivePartUrlsRequest, RequestOptions.none());
        }

        /**
         * Sign parts of a transit upload again. A part URL lives 15 minutes, so an upload that
         * lasts longer asks for the next ones as it goes: the caller is authorized anew each time,
         * on their own open reservation, and every URL still signs the length the size declared at
         * prepare gives it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param signArchivePartUrlsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ArchivePartUrls> archiveImportPartUrls(
                final UUID harborId,
                final String bucketName,
                final SignArchivePartUrlsRequest signArchivePartUrlsRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveImportPartUrls(
                            harborId, bucketName, signArchivePartUrlsRequest, requestOptions)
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
         * Release a transit upload reservation whose upload or import failed, by the <code>
         * upload_operation_id</code> prepare returned: the creator's slot is free at once rather
         * than two hours later, and what was uploaded is removed.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param uploadOperationId the {@code upload_operation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteArchiveImportUpload(
                final UUID harborId, final String bucketName, final UUID uploadOperationId) {
            return deleteArchiveImportUpload(
                    harborId, bucketName, uploadOperationId, RequestOptions.none());
        }

        /**
         * Release a transit upload reservation whose upload or import failed, by the <code>
         * upload_operation_id</code> prepare returned: the creator's slot is free at once rather
         * than two hours later, and what was uploaded is removed.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param uploadOperationId the {@code upload_operation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteArchiveImportUpload(
                final UUID harborId,
                final String bucketName,
                final UUID uploadOperationId,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeDeleteArchiveImportUpload(
                            harborId, bucketName, uploadOperationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArchiveTransitInfo> archiveTransit(
                final UUID harborId, final String bucketName) {
            return archiveTransit(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ArchiveTransitInfo> archiveTransit(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeArchiveTransit(harborId, bucketName, requestOptions)
                    .sendRaw();
        }

        /**
         * Returns an S3 key that reads and writes this one bucket. Requires <code>
         * bucket:credentials_read</code> (Owner tier), not only <code>bucket:read</code>.
         *
         * <p>Idempotent: a repeat call returns the same credential until it is rotated or revoked.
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
         * Returns an S3 key that reads and writes this one bucket. Requires <code>
         * bucket:credentials_read</code> (Owner tier), not only <code>bucket:read</code>.
         *
         * <p>Idempotent: a repeat call returns the same credential until it is rotated or revoked.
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

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketLifecycleResponse> retrieveLifecycle(
                final UUID harborId, final String bucketName) {
            return retrieveLifecycle(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BucketLifecycleResponse> retrieveLifecycle(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeRetrieveLifecycle(harborId, bucketName, requestOptions)
                    .sendRaw();
        }

        /**
         * Replaces the bucket's lifecycle rules. A rule that deletes previous versions, or expires
         * anything on a locked bucket, also needs <code>bucket:protection_update</code>. The answer
         * comes once the backend holds the rules.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketLifecycleRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketLifecycleResponse> updateLifecycle(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketLifecycleResponse> updateLifecycle(
                final UUID harborId,
                final String bucketName,
                final SetBucketLifecycleRequest setBucketLifecycleRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeUpdateLifecycle(
                            harborId, bucketName, setBucketLifecycleRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Removes every lifecycle rule of the bucket. Allowed while the organization's storage is
         * frozen: removing a rule only keeps data. With the zone's lifecycle unavailable or the
         * rules refused, the setting is removed altogether, so the bucket's other changes stop
         * waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketLifecycleResponse> deleteLifecycle(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketLifecycleResponse> deleteLifecycle(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeDeleteLifecycle(harborId, bucketName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectLockResponse> retrieveObjectLock(
                final UUID harborId, final String bucketName) {
            return retrieveObjectLock(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectLockResponse> retrieveObjectLock(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeRetrieveObjectLock(harborId, bucketName, requestOptions)
                    .sendRaw();
        }

        /**
         * Sets or clears the default retention of a locked bucket. The lock itself cannot be
         * removed: there is no DELETE.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketObjectLockRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectLockResponse> updateObjectLock(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectLockResponse> updateObjectLock(
                final UUID harborId,
                final String bucketName,
                final SetBucketObjectLockRequest setBucketObjectLockRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeUpdateObjectLock(
                            harborId, bucketName, setBucketObjectLockRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param transferObjectsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> createObjectTransfer(
                final UUID harborId,
                final String bucketName,
                final TransferObjectsRequest transferObjectsRequest) {
            return createObjectTransfer(
                    harborId, bucketName, transferObjectsRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param transferObjectsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> createObjectTransfer(
                final UUID harborId,
                final String bucketName,
                final TransferObjectsRequest transferObjectsRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeCreateObjectTransfer(
                            harborId, bucketName, transferObjectsRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketVersioningResponse> retrieveVersioning(
                final UUID harborId, final String bucketName) {
            return retrieveVersioning(harborId, bucketName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BucketVersioningResponse> retrieveVersioning(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeRetrieveVersioning(harborId, bucketName, requestOptions)
                    .sendRaw();
        }

        /**
         * Enables or suspends versioning, or (<code>unset</code>) removes a versioning setting the
         * backend never held. The answer comes once the storage backend holds the new state, so the
         * returned status is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketVersioningRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketVersioningResponse> updateVersioning(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketVersioningResponse> updateVersioning(
                final UUID harborId,
                final String bucketName,
                final SetBucketVersioningRequest setBucketVersioningRequest,
                final RequestOptions requestOptions) {
            return Buckets.this
                    .exchangeUpdateVersioning(
                            harborId, bucketName, setBucketVersioningRequest, requestOptions)
                    .sendRaw();
        }
    }
}
