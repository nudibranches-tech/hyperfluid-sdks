// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AcknowledgeChangelogsRequest;
import cloud.hyperfluid.models.ListChangelogsResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code changelogs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ChangelogsAsync {
    private final Changelogs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ChangelogsAsync(Changelogs sync) {
        this.sync = sync;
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
     * <p>Every authenticated user sees the same list. Drafts are not listed.
     *
     * @return the response body, once received
     */
    public CompletableFuture<ListChangelogsResponse> list() {
        return list(RequestOptions.none());
    }

    /**
     * Published release notes, newest first.
     *
     * <p>Every authenticated user sees the same list. Drafts are not listed.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListChangelogsResponse> list(final RequestOptions requestOptions) {
        return sync.exchangeList(requestOptions).sendAsync();
    }

    /**
     * Marks release notes as read for the calling user.
     *
     * <p>Idempotent. Ids that are not published entries are ignored.
     *
     * @param acknowledgeChangelogsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createAcknowledgement(
            final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest) {
        return createAcknowledgement(acknowledgeChangelogsRequest, RequestOptions.none());
    }

    /**
     * Marks release notes as read for the calling user.
     *
     * <p>Idempotent. Ids that are not published entries are ignored.
     *
     * @param acknowledgeChangelogsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createAcknowledgement(
            final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateAcknowledgement(acknowledgeChangelogsRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Published release notes, newest first.
         *
         * <p>Every authenticated user sees the same list. Drafts are not listed.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListChangelogsResponse>> list() {
            return list(RequestOptions.none());
        }

        /**
         * Published release notes, newest first.
         *
         * <p>Every authenticated user sees the same list. Drafts are not listed.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListChangelogsResponse>> list(
                final RequestOptions requestOptions) {
            return sync.exchangeList(requestOptions).sendRawAsync();
        }

        /**
         * Marks release notes as read for the calling user.
         *
         * <p>Idempotent. Ids that are not published entries are ignored.
         *
         * @param acknowledgeChangelogsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createAcknowledgement(
                final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest) {
            return createAcknowledgement(acknowledgeChangelogsRequest, RequestOptions.none());
        }

        /**
         * Marks release notes as read for the calling user.
         *
         * <p>Idempotent. Ids that are not published entries are ignored.
         *
         * @param acknowledgeChangelogsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createAcknowledgement(
                final AcknowledgeChangelogsRequest acknowledgeChangelogsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateAcknowledgement(acknowledgeChangelogsRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
