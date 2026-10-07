// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code newsletter} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Newsletter {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Newsletter(HyperfluidHttpClient client) {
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
     * @return the response body
     */
    public String retrieveUnsubscribe(final String token) {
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
     * @return the response body
     */
    public String retrieveUnsubscribe(final String token, final RequestOptions requestOptions) {
        return exchangeRetrieveUnsubscribe(token, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeRetrieveUnsubscribe(
            final String token, final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/newsletter/unsubscribe")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningText();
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
     * @return the response body
     */
    public String updateUnsubscribe(final String token) {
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
     * @return the response body
     */
    public String updateUnsubscribe(final String token, final RequestOptions requestOptions) {
        return exchangeUpdateUnsubscribe(token, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeUpdateUnsubscribe(
            final String token, final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/newsletter/unsubscribe")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningText();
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
         * @return the status, headers and body
         */
        public ApiResponse<String> retrieveUnsubscribe(final String token) {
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
         * @return the status, headers and body
         */
        public ApiResponse<String> retrieveUnsubscribe(
                final String token, final RequestOptions requestOptions) {
            return Newsletter.this.exchangeRetrieveUnsubscribe(token, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<String> updateUnsubscribe(final String token) {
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
         * @return the status, headers and body
         */
        public ApiResponse<String> updateUnsubscribe(
                final String token, final RequestOptions requestOptions) {
            return Newsletter.this.exchangeUpdateUnsubscribe(token, requestOptions).sendRaw();
        }
    }
}
