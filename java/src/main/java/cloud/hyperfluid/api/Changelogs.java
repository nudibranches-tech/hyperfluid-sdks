// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.AcknowledgeChangelogsRequest;
import cloud.hyperfluid.models.ListChangelogsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code changelogs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Changelogs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Changelogs(HyperfluidHttpClient client) {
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
     * Published release notes, newest first.
     *
     * <p>Platform-wide, so there is no organization in the path and no membership to check: every
     * authenticated user of the deployment sees the same list. Drafts never appear — the repository
     * selects on <code>published</code> server-side.
     *
     * @return the response body
     */
    public ListChangelogsResponse list() {
        return list(RequestOptions.none());
    }

    /**
     * Published release notes, newest first.
     *
     * <p>Platform-wide, so there is no organization in the path and no membership to check: every
     * authenticated user of the deployment sees the same list. Drafts never appear — the repository
     * selects on <code>published</code> server-side.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListChangelogsResponse list(final RequestOptions requestOptions) {
        return exchangeList(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListChangelogsResponse> exchangeList(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/changelogs").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListChangelogsResponse.class);
    }

    /**
     * Marks release notes as read for the calling user.
     *
     * <p>Idempotent. Ids that are not published entries (drafts, deleted rows, invented ids) are
     * ignored rather than rejected, so a stale console cannot make the call fail.
     *
     * @param acknowledgeChangelogsRequest the request body
     */
    public void createAcknowledgement(
            final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest) {
        createAcknowledgement(acknowledgeChangelogsRequest, RequestOptions.none());
    }

    /**
     * Marks release notes as read for the calling user.
     *
     * <p>Idempotent. Ids that are not published entries (drafts, deleted rows, invented ids) are
     * ignored rather than rejected, so a stale console cannot make the call fail.
     *
     * @param acknowledgeChangelogsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createAcknowledgement(
            final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest,
            final RequestOptions requestOptions) {
        exchangeCreateAcknowledgement(acknowledgeChangelogsRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateAcknowledgement(
            final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(acknowledgeChangelogsRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/changelogs/acknowledgements")
                        .build();
        return client.call("POST", url)
                .json(acknowledgeChangelogsRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Published release notes, newest first.
         *
         * <p>Platform-wide, so there is no organization in the path and no membership to check:
         * every authenticated user of the deployment sees the same list. Drafts never appear — the
         * repository selects on <code>published</code> server-side.
         *
         * @return the status, headers and body
         */
        public ApiResponse<ListChangelogsResponse> list() {
            return list(RequestOptions.none());
        }

        /**
         * Published release notes, newest first.
         *
         * <p>Platform-wide, so there is no organization in the path and no membership to check:
         * every authenticated user of the deployment sees the same list. Drafts never appear — the
         * repository selects on <code>published</code> server-side.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListChangelogsResponse> list(final RequestOptions requestOptions) {
            return Changelogs.this.exchangeList(requestOptions).sendRaw();
        }

        /**
         * Marks release notes as read for the calling user.
         *
         * <p>Idempotent. Ids that are not published entries (drafts, deleted rows, invented ids)
         * are ignored rather than rejected, so a stale console cannot make the call fail.
         *
         * @param acknowledgeChangelogsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createAcknowledgement(
                final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest) {
            return createAcknowledgement(acknowledgeChangelogsRequest, RequestOptions.none());
        }

        /**
         * Marks release notes as read for the calling user.
         *
         * <p>Idempotent. Ids that are not published entries (drafts, deleted rows, invented ids)
         * are ignored rather than rejected, so a stale console cannot make the call fail.
         *
         * @param acknowledgeChangelogsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createAcknowledgement(
                final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest,
                final RequestOptions requestOptions) {
            return Changelogs.this
                    .exchangeCreateAcknowledgement(acknowledgeChangelogsRequest, requestOptions)
                    .sendRaw();
        }
    }
}
