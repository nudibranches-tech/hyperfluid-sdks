// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IssueS3KeyRequest;
import cloud.hyperfluid.models.IssuedS3Key;
import cloud.hyperfluid.models.RevokedS3Key;
import cloud.hyperfluid.models.S3KeyListEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code s3_long_lived_keys.s3_keys} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class S3LongLivedKeysS3Keys {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public S3LongLivedKeysS3Keys(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<S3KeyListEntry> list(final UUID harborId) {
        return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<S3KeyListEntry> list(
            final UUID harborId, final S3LongLivedKeysS3KeysListOptions options) {
        return list(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<S3KeyListEntry> list(final UUID harborId, final RequestOptions requestOptions) {
        return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<S3KeyListEntry> list(
            final UUID harborId,
            final S3LongLivedKeysS3KeysListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<S3KeyListEntry>> exchangeList(
            final UUID harborId,
            final S3LongLivedKeysS3KeysListOptions options,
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
                        .addPathSegments("s3-keys");
        String value1 = options.zoneId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("zone_id", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<S3KeyListEntry>>() {});
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @return the response body
     */
    public IssuedS3Key create(final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
        return create(harborId, issueS3KeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IssuedS3Key create(
            final UUID harborId,
            final IssueS3KeyRequest issueS3KeyRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(harborId, issueS3KeyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IssuedS3Key> exchangeCreate(
            final UUID harborId,
            final IssueS3KeyRequest issueS3KeyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(issueS3KeyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("s3-keys")
                        .build();
        return client.call("POST", url)
                .json(issueS3KeyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(IssuedS3Key.class);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @return the response body
     */
    public RevokedS3Key revoke(final UUID harborId, final UUID keyId) {
        return revoke(
                harborId, keyId, S3LongLivedKeysS3KeysRevokeOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public RevokedS3Key revoke(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysS3KeysRevokeOptions options) {
        return revoke(harborId, keyId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RevokedS3Key revoke(
            final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
        return revoke(harborId, keyId, S3LongLivedKeysS3KeysRevokeOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RevokedS3Key revoke(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysS3KeysRevokeOptions options,
            final RequestOptions requestOptions) {
        return exchangeRevoke(harborId, keyId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RevokedS3Key> exchangeRevoke(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysS3KeysRevokeOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(keyId, "key_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("s3-keys")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "key_id",
                                        Utils.encodePathParam("key_id", keyId, "simple", false)));
        String value1 = options.zoneId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("zone_id", value1);
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RevokedS3Key.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> list(final UUID harborId) {
            return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> list(
                final UUID harborId, final S3LongLivedKeysS3KeysListOptions options) {
            return list(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> list(
                final UUID harborId, final RequestOptions requestOptions) {
            return list(harborId, S3LongLivedKeysS3KeysListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> list(
                final UUID harborId,
                final S3LongLivedKeysS3KeysListOptions options,
                final RequestOptions requestOptions) {
            return S3LongLivedKeysS3Keys.this
                    .exchangeList(harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IssuedS3Key> create(
                final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
            return create(harborId, issueS3KeyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IssuedS3Key> create(
                final UUID harborId,
                final IssueS3KeyRequest issueS3KeyRequest,
                final RequestOptions requestOptions) {
            return S3LongLivedKeysS3Keys.this
                    .exchangeCreate(harborId, issueS3KeyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RevokedS3Key> revoke(final UUID harborId, final UUID keyId) {
            return revoke(
                    harborId,
                    keyId,
                    S3LongLivedKeysS3KeysRevokeOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RevokedS3Key> revoke(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysS3KeysRevokeOptions options) {
            return revoke(harborId, keyId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RevokedS3Key> revoke(
                final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
            return revoke(
                    harborId, keyId, S3LongLivedKeysS3KeysRevokeOptions.none(), requestOptions);
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RevokedS3Key> revoke(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysS3KeysRevokeOptions options,
                final RequestOptions requestOptions) {
            return S3LongLivedKeysS3Keys.this
                    .exchangeRevoke(harborId, keyId, options, requestOptions)
                    .sendRaw();
        }
    }
}
