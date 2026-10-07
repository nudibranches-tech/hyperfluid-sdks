// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code newsletter} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class NewsletterAsync {
    private final Newsletter sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public NewsletterAsync(Newsletter sync) {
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
     * Render the confirmation page.
     *
     * <p>Deliberately does **not** opt anyone out. Corporate mail scanners, link checkers and chat
     * link-preview bots follow every URL in a message before a human sees it; acting on the GET
     * would unsubscribe people who never clicked. The page's button issues the POST below.
     *
     * <p>Answers 200 for an unknown token too. Telling a caller whether a token exists turns this
     * route into an oracle for guessing them, and there is nothing a real recipient can do with the
     * distinction anyway.
     *
     * @param token the {@code token} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<String> retrieveUnsubscribe(final String token) {
        return retrieveUnsubscribe(token, RequestOptions.none());
    }

    /**
     * Render the confirmation page.
     *
     * <p>Deliberately does **not** opt anyone out. Corporate mail scanners, link checkers and chat
     * link-preview bots follow every URL in a message before a human sees it; acting on the GET
     * would unsubscribe people who never clicked. The page's button issues the POST below.
     *
     * <p>Answers 200 for an unknown token too. Telling a caller whether a token exists turns this
     * route into an oracle for guessing them, and there is nothing a real recipient can do with the
     * distinction anyway.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> retrieveUnsubscribe(
            final String token, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveUnsubscribe(token, requestOptions).sendAsync();
    }

    /**
     * Record the opt-out.
     *
     * <p>Serves two callers with one handler: the confirmation form above, and the mail provider's
     * RFC 8058 one-click POST (body <code>List-Unsubscribe=One-Click</code>, which needs no parsing
     * — the URL identifies the person, and there is only one thing to do).
     *
     * <p>Idempotent, and 200 whether or not the token matched: a recipient who clicks twice, or
     * whose provider POSTs after they already used the link, has done nothing wrong and should see
     * the same confirmation.
     *
     * @param token the {@code token} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<String> updateUnsubscribe(final String token) {
        return updateUnsubscribe(token, RequestOptions.none());
    }

    /**
     * Record the opt-out.
     *
     * <p>Serves two callers with one handler: the confirmation form above, and the mail provider's
     * RFC 8058 one-click POST (body <code>List-Unsubscribe=One-Click</code>, which needs no parsing
     * — the URL identifies the person, and there is only one thing to do).
     *
     * <p>Idempotent, and 200 whether or not the token matched: a recipient who clicks twice, or
     * whose provider POSTs after they already used the link, has done nothing wrong and should see
     * the same confirmation.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> updateUnsubscribe(
            final String token, final RequestOptions requestOptions) {
        return sync.exchangeUpdateUnsubscribe(token, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Render the confirmation page.
         *
         * <p>Deliberately does **not** opt anyone out. Corporate mail scanners, link checkers and
         * chat link-preview bots follow every URL in a message before a human sees it; acting on
         * the GET would unsubscribe people who never clicked. The page's button issues the POST
         * below.
         *
         * <p>Answers 200 for an unknown token too. Telling a caller whether a token exists turns
         * this route into an oracle for guessing them, and there is nothing a real recipient can do
         * with the distinction anyway.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> retrieveUnsubscribe(final String token) {
            return retrieveUnsubscribe(token, RequestOptions.none());
        }

        /**
         * Render the confirmation page.
         *
         * <p>Deliberately does **not** opt anyone out. Corporate mail scanners, link checkers and
         * chat link-preview bots follow every URL in a message before a human sees it; acting on
         * the GET would unsubscribe people who never clicked. The page's button issues the POST
         * below.
         *
         * <p>Answers 200 for an unknown token too. Telling a caller whether a token exists turns
         * this route into an oracle for guessing them, and there is nothing a real recipient can do
         * with the distinction anyway.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> retrieveUnsubscribe(
                final String token, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveUnsubscribe(token, requestOptions).sendRawAsync();
        }

        /**
         * Record the opt-out.
         *
         * <p>Serves two callers with one handler: the confirmation form above, and the mail
         * provider's RFC 8058 one-click POST (body <code>List-Unsubscribe=One-Click</code>, which
         * needs no parsing — the URL identifies the person, and there is only one thing to do).
         *
         * <p>Idempotent, and 200 whether or not the token matched: a recipient who clicks twice, or
         * whose provider POSTs after they already used the link, has done nothing wrong and should
         * see the same confirmation.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> updateUnsubscribe(final String token) {
            return updateUnsubscribe(token, RequestOptions.none());
        }

        /**
         * Record the opt-out.
         *
         * <p>Serves two callers with one handler: the confirmation form above, and the mail
         * provider's RFC 8058 one-click POST (body <code>List-Unsubscribe=One-Click</code>, which
         * needs no parsing — the URL identifies the person, and there is only one thing to do).
         *
         * <p>Idempotent, and 200 whether or not the token matched: a recipient who clicks twice, or
         * whose provider POSTs after they already used the link, has done nothing wrong and should
         * see the same confirmation.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> updateUnsubscribe(
                final String token, final RequestOptions requestOptions) {
            return sync.exchangeUpdateUnsubscribe(token, requestOptions).sendRawAsync();
        }
    }
}
