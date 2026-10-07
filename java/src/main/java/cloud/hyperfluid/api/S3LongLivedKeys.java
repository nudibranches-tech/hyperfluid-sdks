// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IssueS3KeyRequest;
import cloud.hyperfluid.models.IssueScopedS3KeyRequest;
import cloud.hyperfluid.models.IssuedS3Key;
import cloud.hyperfluid.models.IssuedScopedS3Key;
import cloud.hyperfluid.models.RevokedS3Key;
import cloud.hyperfluid.models.S3KeyListEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code s3_long_lived_keys} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class S3LongLivedKeys {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public S3LongLivedKeys(HyperfluidHttpClient client) {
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
    public List<S3KeyListEntry> listHarborS3Keys(final UUID harborId) {
        return listHarborS3Keys(
                harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<S3KeyListEntry> listHarborS3Keys(
            final UUID harborId, final S3LongLivedKeysListHarborS3KeysOptions options) {
        return listHarborS3Keys(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<S3KeyListEntry> listHarborS3Keys(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborS3Keys(
                harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<S3KeyListEntry> listHarborS3Keys(
            final UUID harborId,
            final S3LongLivedKeysListHarborS3KeysOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborS3Keys(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<S3KeyListEntry>> exchangeListHarborS3Keys(
            final UUID harborId,
            final S3LongLivedKeysListHarborS3KeysOptions options,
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
    public IssuedS3Key createHarborS3Key(
            final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
        return createHarborS3Key(harborId, issueS3KeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueS3KeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IssuedS3Key createHarborS3Key(
            final UUID harborId,
            final IssueS3KeyRequest issueS3KeyRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateHarborS3Key(harborId, issueS3KeyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IssuedS3Key> exchangeCreateHarborS3Key(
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
    public RevokedS3Key revokeS3Key(final UUID harborId, final UUID keyId) {
        return revokeS3Key(
                harborId, keyId, S3LongLivedKeysRevokeS3KeyOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public RevokedS3Key revokeS3Key(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysRevokeS3KeyOptions options) {
        return revokeS3Key(harborId, keyId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RevokedS3Key revokeS3Key(
            final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
        return revokeS3Key(
                harborId, keyId, S3LongLivedKeysRevokeS3KeyOptions.none(), requestOptions);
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
    public RevokedS3Key revokeS3Key(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysRevokeS3KeyOptions options,
            final RequestOptions requestOptions) {
        return exchangeRevokeS3Key(harborId, keyId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RevokedS3Key> exchangeRevokeS3Key(
            final UUID harborId,
            final UUID keyId,
            final S3LongLivedKeysRevokeS3KeyOptions options,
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

    /**
     * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under each)
     * and a chosen set of data-plane verbs shared across all of them.
     *
     * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
     * account, the console creates a dedicated, customer-owned one carrying exactly the requested
     * grants and mints the key for it. The account is a normal service account — visible in IAM,
     * deletable by the customer — so revoking the key is either revoking it or deleting the
     * account. The grants are unanchored (not platform-owned), so the customer keeps full control
     * of them.
     *
     * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
     * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
     * granted under that same tenant. This is correct only because all requested buckets belong to
     * that one resolved zone — the frontend must only ever offer same-zone buckets in the picker.
     * See [<code>scoped_bucket_paths</code>].
     *
     * <p>If anything after the account is created fails, the account is torn down best-effort so a
     * half-provisioned identity is not left behind.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueScopedS3KeyRequest the request body
     * @return the response body
     */
    public IssuedScopedS3Key createHarborScopedS3Key(
            final UUID harborId, final IssueScopedS3KeyRequest issueScopedS3KeyRequest) {
        return createHarborScopedS3Key(harborId, issueScopedS3KeyRequest, RequestOptions.none());
    }

    /**
     * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under each)
     * and a chosen set of data-plane verbs shared across all of them.
     *
     * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
     * account, the console creates a dedicated, customer-owned one carrying exactly the requested
     * grants and mints the key for it. The account is a normal service account — visible in IAM,
     * deletable by the customer — so revoking the key is either revoking it or deleting the
     * account. The grants are unanchored (not platform-owned), so the customer keeps full control
     * of them.
     *
     * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
     * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
     * granted under that same tenant. This is correct only because all requested buckets belong to
     * that one resolved zone — the frontend must only ever offer same-zone buckets in the picker.
     * See [<code>scoped_bucket_paths</code>].
     *
     * <p>If anything after the account is created fails, the account is torn down best-effort so a
     * half-provisioned identity is not left behind.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param issueScopedS3KeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IssuedScopedS3Key createHarborScopedS3Key(
            final UUID harborId,
            final IssueScopedS3KeyRequest issueScopedS3KeyRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateHarborScopedS3Key(harborId, issueScopedS3KeyRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IssuedScopedS3Key> exchangeCreateHarborScopedS3Key(
            final UUID harborId,
            final IssueScopedS3KeyRequest issueScopedS3KeyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(issueScopedS3KeyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("scoped-s3-keys")
                        .build();
        return client.call("POST", url)
                .json(issueScopedS3KeyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(IssuedScopedS3Key.class);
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
        public ApiResponse<List<S3KeyListEntry>> listHarborS3Keys(final UUID harborId) {
            return listHarborS3Keys(
                    harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> listHarborS3Keys(
                final UUID harborId, final S3LongLivedKeysListHarborS3KeysOptions options) {
            return listHarborS3Keys(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> listHarborS3Keys(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborS3Keys(
                    harborId, S3LongLivedKeysListHarborS3KeysOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<S3KeyListEntry>> listHarborS3Keys(
                final UUID harborId,
                final S3LongLivedKeysListHarborS3KeysOptions options,
                final RequestOptions requestOptions) {
            return S3LongLivedKeys.this
                    .exchangeListHarborS3Keys(harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IssuedS3Key> createHarborS3Key(
                final UUID harborId, final IssueS3KeyRequest issueS3KeyRequest) {
            return createHarborS3Key(harborId, issueS3KeyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/s3-keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueS3KeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IssuedS3Key> createHarborS3Key(
                final UUID harborId,
                final IssueS3KeyRequest issueS3KeyRequest,
                final RequestOptions requestOptions) {
            return S3LongLivedKeys.this
                    .exchangeCreateHarborS3Key(harborId, issueS3KeyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RevokedS3Key> revokeS3Key(final UUID harborId, final UUID keyId) {
            return revokeS3Key(
                    harborId,
                    keyId,
                    S3LongLivedKeysRevokeS3KeyOptions.none(),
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
        public ApiResponse<RevokedS3Key> revokeS3Key(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysRevokeS3KeyOptions options) {
            return revokeS3Key(harborId, keyId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RevokedS3Key> revokeS3Key(
                final UUID harborId, final UUID keyId, final RequestOptions requestOptions) {
            return revokeS3Key(
                    harborId, keyId, S3LongLivedKeysRevokeS3KeyOptions.none(), requestOptions);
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
        public ApiResponse<RevokedS3Key> revokeS3Key(
                final UUID harborId,
                final UUID keyId,
                final S3LongLivedKeysRevokeS3KeyOptions options,
                final RequestOptions requestOptions) {
            return S3LongLivedKeys.this
                    .exchangeRevokeS3Key(harborId, keyId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under
         * each) and a chosen set of data-plane verbs shared across all of them.
         *
         * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
         * account, the console creates a dedicated, customer-owned one carrying exactly the
         * requested grants and mints the key for it. The account is a normal service account —
         * visible in IAM, deletable by the customer — so revoking the key is either revoking it or
         * deleting the account. The grants are unanchored (not platform-owned), so the customer
         * keeps full control of them.
         *
         * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
         * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
         * granted under that same tenant. This is correct only because all requested buckets belong
         * to that one resolved zone — the frontend must only ever offer same-zone buckets in the
         * picker. See [<code>scoped_bucket_paths</code>].
         *
         * <p>If anything after the account is created fails, the account is torn down best-effort
         * so a half-provisioned identity is not left behind.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueScopedS3KeyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IssuedScopedS3Key> createHarborScopedS3Key(
                final UUID harborId, final IssueScopedS3KeyRequest issueScopedS3KeyRequest) {
            return createHarborScopedS3Key(
                    harborId, issueScopedS3KeyRequest, RequestOptions.none());
        }

        /**
         * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under
         * each) and a chosen set of data-plane verbs shared across all of them.
         *
         * <p>This is the "generate a scoped key" flow: rather than the caller bringing a service
         * account, the console creates a dedicated, customer-owned one carrying exactly the
         * requested grants and mints the key for it. The account is a normal service account —
         * visible in IAM, deletable by the customer — so revoking the key is either revoking it or
         * deleting the account. The grants are unanchored (not platform-owned), so the customer
         * keeps full control of them.
         *
         * <p>The route resolves exactly ONE gateway target (one zone, hence one Ceph <code>
         * target.tenant</code>) for the whole request, so every bucket in <code>scopes</code> is
         * granted under that same tenant. This is correct only because all requested buckets belong
         * to that one resolved zone — the frontend must only ever offer same-zone buckets in the
         * picker. See [<code>scoped_bucket_paths</code>].
         *
         * <p>If anything after the account is created fails, the account is torn down best-effort
         * so a half-provisioned identity is not left behind.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param issueScopedS3KeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IssuedScopedS3Key> createHarborScopedS3Key(
                final UUID harborId,
                final IssueScopedS3KeyRequest issueScopedS3KeyRequest,
                final RequestOptions requestOptions) {
            return S3LongLivedKeys.this
                    .exchangeCreateHarborScopedS3Key(
                            harborId, issueScopedS3KeyRequest, requestOptions)
                    .sendRaw();
        }
    }
}
