// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DescribeView;
import cloud.hyperfluid.models.DropDescribeRequest;
import cloud.hyperfluid.models.KeepDescribeRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.changes.describe} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class YggdrasilChangesDescribe {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilChangesDescribe(HyperfluidHttpClient client) {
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
     * The proposals of a describe Change, each with its origin and what became of it, the crawl and
     * the Assistant at work. One database read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public DescribeView retrieve(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return retrieve(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * The proposals of a describe Change, each with its origin and what became of it, the crawl and
     * the Assistant at work. One database read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DescribeView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DescribeView> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("describe")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DescribeView.class);
    }

    /**
     * Ask the Assistant again, after it failed or stopped.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public DescribeView assistant(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return assistant(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Ask the Assistant again, after it failed or stopped.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DescribeView assistant(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeAssistant(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DescribeView> exchangeAssistant(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("describe/assistant")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(DescribeView.class);
    }

    /**
     * Drop proposals: they stay out of the Spec.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropDescribeRequest the request body
     * @return the response body
     */
    public DescribeView drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropDescribeRequest dropDescribeRequest) {
        return drop(organizationId, harborId, changeId, dropDescribeRequest, RequestOptions.none());
    }

    /**
     * Drop proposals: they stay out of the Spec.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropDescribeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DescribeView drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropDescribeRequest dropDescribeRequest,
            final RequestOptions requestOptions) {
        return exchangeDrop(organizationId, harborId, changeId, dropDescribeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DescribeView> exchangeDrop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropDescribeRequest dropDescribeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(dropDescribeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("describe/drop")
                        .build();
        return client.call("POST", url)
                .json(dropDescribeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(DescribeView.class);
    }

    /**
     * Keep proposals (as proposed, or with the person's words), or every proposal read from files:
     * written to the branch as the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param keepDescribeRequest the request body
     * @return the response body
     */
    public DescribeView keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepDescribeRequest keepDescribeRequest) {
        return keep(organizationId, harborId, changeId, keepDescribeRequest, RequestOptions.none());
    }

    /**
     * Keep proposals (as proposed, or with the person's words), or every proposal read from files:
     * written to the branch as the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param keepDescribeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DescribeView keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepDescribeRequest keepDescribeRequest,
            final RequestOptions requestOptions) {
        return exchangeKeep(organizationId, harborId, changeId, keepDescribeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DescribeView> exchangeKeep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepDescribeRequest keepDescribeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(keepDescribeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("describe/keep")
                        .build();
        return client.call("POST", url)
                .json(keepDescribeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(DescribeView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The proposals of a describe Change, each with its origin and what became of it, the crawl
         * and the Assistant at work. One database read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> retrieve(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return retrieve(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * The proposals of a describe Change, each with its origin and what became of it, the crawl
         * and the Assistant at work. One database read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChangesDescribe.this
                    .exchangeRetrieve(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Ask the Assistant again, after it failed or stopped.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> assistant(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return assistant(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Ask the Assistant again, after it failed or stopped.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> assistant(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChangesDescribe.this
                    .exchangeAssistant(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Drop proposals: they stay out of the Spec.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param dropDescribeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropDescribeRequest dropDescribeRequest) {
            return drop(
                    organizationId, harborId, changeId, dropDescribeRequest, RequestOptions.none());
        }

        /**
         * Drop proposals: they stay out of the Spec.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param dropDescribeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropDescribeRequest dropDescribeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesDescribe.this
                    .exchangeDrop(
                            organizationId, harborId, changeId, dropDescribeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Keep proposals (as proposed, or with the person's words), or every proposal read from
         * files: written to the branch as the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param keepDescribeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepDescribeRequest keepDescribeRequest) {
            return keep(
                    organizationId, harborId, changeId, keepDescribeRequest, RequestOptions.none());
        }

        /**
         * Keep proposals (as proposed, or with the person's words), or every proposal read from
         * files: written to the branch as the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param keepDescribeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DescribeView> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepDescribeRequest keepDescribeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesDescribe.this
                    .exchangeKeep(
                            organizationId, harborId, changeId, keepDescribeRequest, requestOptions)
                    .sendRaw();
        }
    }
}
