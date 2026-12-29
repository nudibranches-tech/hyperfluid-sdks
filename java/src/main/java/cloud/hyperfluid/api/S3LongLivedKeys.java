// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IssueScopedS3KeyRequest;
import cloud.hyperfluid.models.IssuedScopedS3Key;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code s3_long_lived_keys} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class S3LongLivedKeys {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final S3LongLivedKeysS3Keys s3Keys;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public S3LongLivedKeys(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.s3Keys = new S3LongLivedKeysS3Keys(client);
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
     * The {@code s3_keys} operations.
     *
     * @return the operations
     */
    public S3LongLivedKeysS3Keys s3Keys() {
        return s3Keys;
    }

    /**
     * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under each)
     * and a chosen set of data-plane verbs shared across all of them.
     *
     * <p>A dedicated service account is created with exactly the requested grants, and the key is
     * issued for it. The account belongs to the organization: revoke the key, or delete the
     * account, to end the access.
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
     * <p>A dedicated service account is created with exactly the requested grants, and the key is
     * issued for it. The account belongs to the organization: revoke the key, or delete the
     * account, to end the access.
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
         * The {@code s3_keys} operations.
         *
         * @return the operations
         */
        public S3LongLivedKeysS3Keys.WithRawResponse s3Keys() {
            return S3LongLivedKeys.this.s3Keys.withRawResponse();
        }

        /**
         * Issue a long-lived S3 key confined to one or more buckets (optionally to prefixes under
         * each) and a chosen set of data-plane verbs shared across all of them.
         *
         * <p>A dedicated service account is created with exactly the requested grants, and the key
         * is issued for it. The account belongs to the organization: revoke the key, or delete the
         * account, to end the access.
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
         * <p>A dedicated service account is created with exactly the requested grants, and the key
         * is issued for it. The account belongs to the organization: revoke the key, or delete the
         * account, to end the access.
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
