// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BucketObjectDetails;
import cloud.hyperfluid.models.BucketObjectListing;
import cloud.hyperfluid.models.DeletePrefixResult;
import cloud.hyperfluid.streaming.BinaryResponse;
import cloud.hyperfluid.streaming.Upload;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code buckets.objects} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class BucketsObjects {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final BucketsObjectsVersions versions;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public BucketsObjects(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.versions = new BucketsObjectsVersions(client);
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
    public BucketsObjectsVersions versions() {
        return versions;
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketObjectListing list(final UUID harborId, final String bucketName) {
        return list(harborId, bucketName, BucketsObjectsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public BucketObjectListing list(
            final UUID harborId, final String bucketName, final BucketsObjectsListOptions options) {
        return list(harborId, bucketName, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BucketObjectListing list(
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
     * @return the response body
     */
    public BucketObjectListing list(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(harborId, bucketName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketObjectListing> exchangeList(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsListOptions options,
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
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("objects");
        String value1 = options.prefix().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("prefix", value1);
        }
        String value2 = options.delimiter().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("delimiter", value2);
        }
        String value3 = options.continuationToken().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("continuation_token", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BucketObjectListing.class);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     */
    public void delete(final UUID harborId, final String bucketName, final String key) {
        delete(harborId, bucketName, key, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        exchangeDelete(harborId, bucketName, key, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(key, "key");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("objects");
        url.addQueryParameter("key", key);
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body
     */
    public BucketObjectDetails listDetails(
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
     * @return the response body
     */
    public BucketObjectDetails listDetails(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        return exchangeListDetails(harborId, bucketName, key, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketObjectDetails> exchangeListDetails(
            final UUID harborId,
            final String bucketName,
            final String key,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(key, "key");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("objects/details");
        url.addQueryParameter("key", key);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BucketObjectDetails.class);
    }

    /**
     * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only these
     * bytes.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(final UUID harborId, final String bucketName, final String key) {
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(
            final UUID harborId,
            final String bucketName,
            final String key,
            final BucketsObjectsDownloadOptions options,
            final RequestOptions requestOptions) {
        return exchangeDownload(harborId, bucketName, key, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeDownload(
            final UUID harborId,
            final String bucketName,
            final String key,
            final BucketsObjectsDownloadOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(key, "key");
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
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("objects/download");
        url.addQueryParameter("key", key);
        String value2 = options.versionId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("version_id", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "416")
                .options(requestOptions)
                .returningBinary();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param prefix the {@code prefix} required parameter
     * @return the response body
     */
    public DeletePrefixResult deletePrefix(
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
     * @return the response body
     */
    public DeletePrefixResult deletePrefix(
            final UUID harborId,
            final String bucketName,
            final String prefix,
            final RequestOptions requestOptions) {
        return exchangeDeletePrefix(harborId, bucketName, prefix, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DeletePrefixResult> exchangeDeletePrefix(
            final UUID harborId,
            final String bucketName,
            final String prefix,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(prefix, "prefix");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("objects/prefix");
        url.addQueryParameter("prefix", prefix);
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(DeletePrefixResult.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param body the request body
     */
    public void upload(
            final UUID harborId, final String bucketName, final String key, final Upload body) {
        upload(harborId, bucketName, key, body, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void upload(
            final UUID harborId,
            final String bucketName,
            final String key,
            final Upload body,
            final RequestOptions requestOptions) {
        exchangeUpload(harborId, bucketName, key, body, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpload(
            final UUID harborId,
            final String bucketName,
            final String key,
            final Upload body,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(body, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("buckets")
                        .addPathSegment(Utils.pathSegment("bucket_name", bucketName))
                        .addPathSegments("objects/upload");
        url.addQueryParameter("key", key);
        return client.call("POST", url.build())
                .body(body.toRequestBody("application/octet-stream"))
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "413")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code versions} operations.
         *
         * @return the operations
         */
        public BucketsObjectsVersions.WithRawResponse versions() {
            return BucketsObjects.this.versions.withRawResponse();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectListing> list(final UUID harborId, final String bucketName) {
            return list(
                    harborId, bucketName, BucketsObjectsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectListing> list(
                final UUID harborId,
                final String bucketName,
                final BucketsObjectsListOptions options,
                final RequestOptions requestOptions) {
            return BucketsObjects.this
                    .exchangeList(harborId, bucketName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return BucketsObjects.this
                    .exchangeDelete(harborId, bucketName, key, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectDetails> listDetails(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectDetails> listDetails(
                final UUID harborId,
                final String bucketName,
                final String key,
                final RequestOptions requestOptions) {
            return BucketsObjects.this
                    .exchangeListDetails(harborId, bucketName, key, requestOptions)
                    .sendRaw();
        }

        /**
         * Streams an object. A <code>Range</code> header (<code>bytes=0-1023</code>) reads only
         * these bytes.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
                final UUID harborId,
                final String bucketName,
                final String key,
                final BucketsObjectsDownloadOptions options,
                final RequestOptions requestOptions) {
            return BucketsObjects.this
                    .exchangeDownload(harborId, bucketName, key, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param prefix the {@code prefix} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<DeletePrefixResult> deletePrefix(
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
         * @return the status, headers and body
         */
        public ApiResponse<DeletePrefixResult> deletePrefix(
                final UUID harborId,
                final String bucketName,
                final String prefix,
                final RequestOptions requestOptions) {
            return BucketsObjects.this
                    .exchangeDeletePrefix(harborId, bucketName, prefix, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param body the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> upload(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> upload(
                final UUID harborId,
                final String bucketName,
                final String key,
                final Upload body,
                final RequestOptions requestOptions) {
            return BucketsObjects.this
                    .exchangeUpload(harborId, bucketName, key, body, requestOptions)
                    .sendRaw();
        }
    }
}
