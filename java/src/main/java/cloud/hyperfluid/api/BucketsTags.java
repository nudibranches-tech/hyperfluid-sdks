// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BucketTagsView;
import cloud.hyperfluid.models.SetBucketTagsRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code buckets.tags} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class BucketsTags {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public BucketsTags(HyperfluidHttpClient client) {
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
     * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
     * returned view is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketTagsRequest the request body
     * @return the response body
     */
    public BucketTagsView update(
            final UUID harborId,
            final String bucketName,
            final SetBucketTagsRequest setBucketTagsRequest) {
        return update(harborId, bucketName, setBucketTagsRequest, RequestOptions.none());
    }

    /**
     * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
     * returned view is the applied one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     * @param setBucketTagsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BucketTagsView update(
            final UUID harborId,
            final String bucketName,
            final SetBucketTagsRequest setBucketTagsRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(harborId, bucketName, setBucketTagsRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BucketTagsView> exchangeUpdate(
            final UUID harborId,
            final String bucketName,
            final SetBucketTagsRequest setBucketTagsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(setBucketTagsRequest, "body");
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
                        .addPathSegments("tags")
                        .build();
        return client.call("PUT", url)
                .json(setBucketTagsRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(BucketTagsView.class);
    }

    /**
     * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with it
     * unavailable (a create-time tag set the zone refused) the setting is removed altogether, so
     * the bucket's other changes stop waiting on it.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param bucketName the {@code bucket_name} path parameter
     */
    public void delete(final UUID harborId, final String bucketName) {
        delete(harborId, bucketName, RequestOptions.none());
    }

    /**
     * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with it
     * unavailable (a create-time tag set the zone refused) the setting is removed altogether, so
     * the bucket's other changes stop waiting on it.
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
                        .addPathSegments("tags")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
         * returned view is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketTagsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BucketTagsView> update(
                final UUID harborId,
                final String bucketName,
                final SetBucketTagsRequest setBucketTagsRequest) {
            return update(harborId, bucketName, setBucketTagsRequest, RequestOptions.none());
        }

        /**
         * Replaces the bucket's tag set. The answer comes once the storage backend holds it, so the
         * returned view is the applied one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param setBucketTagsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BucketTagsView> update(
                final UUID harborId,
                final String bucketName,
                final SetBucketTagsRequest setBucketTagsRequest,
                final RequestOptions requestOptions) {
            return BucketsTags.this
                    .exchangeUpdate(harborId, bucketName, setBucketTagsRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with
         * it unavailable (a create-time tag set the zone refused) the setting is removed
         * altogether, so the bucket's other changes stop waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID harborId, final String bucketName) {
            return delete(harborId, bucketName, RequestOptions.none());
        }

        /**
         * Removes the bucket's tags. With the zone's tagging available the tag set is emptied; with
         * it unavailable (a create-time tag set the zone refused) the setting is removed
         * altogether, so the bucket's other changes stop waiting on it.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param bucketName the {@code bucket_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId, final String bucketName, final RequestOptions requestOptions) {
            return BucketsTags.this.exchangeDelete(harborId, bucketName, requestOptions).sendRaw();
        }
    }
}
