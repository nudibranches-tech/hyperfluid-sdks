// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ArchiveDownloadResponse;
import cloud.hyperfluid.models.BucketArchiveOperation;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code buckets.archive_operations} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class BucketsArchiveOperations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public BucketsArchiveOperations(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public List<BucketArchiveOperation> list(final UUID harborId, final String bucketName) {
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
     * @return the response body
     */
    public List<BucketArchiveOperation> list(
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
     * @return the response body
     */
    public List<BucketArchiveOperation> list(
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
     * @return the response body
     */
    public List<BucketArchiveOperation> list(
            final UUID harborId,
            final String bucketName,
            final BucketsArchiveOperationsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(harborId, bucketName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<BucketArchiveOperation>> exchangeList(
            final UUID harborId,
            final String bucketName,
            final BucketsArchiveOperationsListOptions options,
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
                        .addPathSegments("archive-operations");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<BucketArchiveOperation>>() {});
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @return the response body
     */
    public BucketArchiveOperation retrieve(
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
     * @return the response body
     */
    public BucketArchiveOperation retrieve(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(harborId, bucketName, operationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketArchiveOperation> exchangeRetrieve(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(operationId, "operation_id");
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
                        .addPathSegments("archive-operations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "operation_id",
                                        Utils.encodePathParam(
                                                "operation_id", operationId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BucketArchiveOperation.class);
    }

    /**
     * {@code GET
     * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @return the response body
     */
    public ArchiveDownloadResponse download(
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
     * @return the response body
     */
    public ArchiveDownloadResponse download(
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
     * @return the response body
     */
    public ArchiveDownloadResponse download(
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
     * @return the response body
     */
    public ArchiveDownloadResponse download(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final BucketsArchiveOperationsDownloadOptions options,
            final RequestOptions requestOptions) {
        return exchangeDownload(harborId, bucketName, operationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArchiveDownloadResponse> exchangeDownload(
            final UUID harborId,
            final String bucketName,
            final UUID operationId,
            final BucketsArchiveOperationsDownloadOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(operationId, "operation_id");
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
                        .addPathSegments("archive-operations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "operation_id",
                                        Utils.encodePathParam(
                                                "operation_id", operationId, "simple", false)))
                        .addPathSegments("download");
        Long value1 = options.expiresIn().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("expires_in", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ArchiveDownloadResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<BucketArchiveOperation>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<BucketArchiveOperation>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<BucketArchiveOperation>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<BucketArchiveOperation>> list(
                final UUID harborId,
                final String bucketName,
                final BucketsArchiveOperationsListOptions options,
                final RequestOptions requestOptions) {
            return BucketsArchiveOperations.this
                    .exchangeList(harborId, bucketName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketArchiveOperation> retrieve(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final RequestOptions requestOptions) {
            return BucketsArchiveOperations.this
                    .exchangeRetrieve(harborId, bucketName, operationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArchiveDownloadResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArchiveDownloadResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArchiveDownloadResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<ArchiveDownloadResponse> download(
                final UUID harborId,
                final String bucketName,
                final UUID operationId,
                final BucketsArchiveOperationsDownloadOptions options,
                final RequestOptions requestOptions) {
            return BucketsArchiveOperations.this
                    .exchangeDownload(harborId, bucketName, operationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
