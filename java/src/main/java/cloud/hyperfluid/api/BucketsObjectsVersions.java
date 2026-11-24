// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BucketObjectVersionListing;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code buckets.objects.versions} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class BucketsObjectsVersions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public BucketsObjectsVersions(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @return the response body
     */
    public BucketObjectVersionListing list(final UUID harborId, final String bucketName) {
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
     * @return the response body
     */
    public BucketObjectVersionListing list(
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
     * @return the response body
     */
    public BucketObjectVersionListing list(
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
     * @return the response body
     */
    public BucketObjectVersionListing list(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsVersionsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(harborId, bucketName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketObjectVersionListing> exchangeList(
            final UUID harborId,
            final String bucketName,
            final BucketsObjectsVersionsListOptions options,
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
                        .addPathSegments("objects/versions");
        String value1 = options.prefix().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("prefix", value1);
        }
        String value2 = options.delimiter().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("delimiter", value2);
        }
        String value3 = options.keyMarker().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("key_marker", value3);
        }
        String value4 = options.versionIdMarker().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("version_id_marker", value4);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(BucketObjectVersionListing.class);
    }

    /**
     * Deletes one version for good, or removes a delete marker (which makes the version under it
     * current again). Nothing brings a deleted version back.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param key the {@code key} required parameter
     * @param versionId the {@code version_id} required parameter
     */
    public void delete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId) {
        delete(harborId, bucketName, key, versionId, RequestOptions.none());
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
     */
    public void delete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId,
            final RequestOptions requestOptions) {
        exchangeDelete(harborId, bucketName, key, versionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(versionId, "version_id");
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
                        .addPathSegments("objects/versions");
        url.addQueryParameter("key", key);
        url.addQueryParameter("version_id", versionId);
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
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
     */
    public void restore(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId) {
        restore(harborId, bucketName, key, versionId, RequestOptions.none());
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
     */
    public void restore(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId,
            final RequestOptions requestOptions) {
        exchangeRestore(harborId, bucketName, key, versionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRestore(
            final UUID harborId,
            final String bucketName,
            final String key,
            final String versionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(versionId, "version_id");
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
                        .addPathSegments("objects/versions/restore");
        url.addQueryParameter("key", key);
        url.addQueryParameter("version_id", versionId);
        return client.call("POST", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectVersionListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectVersionListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectVersionListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<BucketObjectVersionListing> list(
                final UUID harborId,
                final String bucketName,
                final BucketsObjectsVersionsListOptions options,
                final RequestOptions requestOptions) {
            return BucketsObjectsVersions.this
                    .exchangeList(harborId, bucketName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Deletes one version for good, or removes a delete marker (which makes the version under
         * it current again). Nothing brings a deleted version back.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param key the {@code key} required parameter
         * @param versionId the {@code version_id} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId,
                final String bucketName,
                final String key,
                final String versionId,
                final RequestOptions requestOptions) {
            return BucketsObjectsVersions.this
                    .exchangeDelete(harborId, bucketName, key, versionId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> restore(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> restore(
                final UUID harborId,
                final String bucketName,
                final String key,
                final String versionId,
                final RequestOptions requestOptions) {
            return BucketsObjectsVersions.this
                    .exchangeRestore(harborId, bucketName, key, versionId, requestOptions)
                    .sendRaw();
        }
    }
}
