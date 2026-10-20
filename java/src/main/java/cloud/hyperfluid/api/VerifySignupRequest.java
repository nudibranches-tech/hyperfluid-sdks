// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.VerifySignupRequestBody;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code verify_signup_request} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class VerifySignupRequest {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VerifySignupRequest(HyperfluidHttpClient client) {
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
     * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
     * (invalid/expired code) — never confirming or denying whether a given id/email exists beyond
     * what the caller already knows (they hold the id returned by the create call).
     *
     * @param id the {@code id} path parameter
     * @param verifySignupRequestBody the request body
     */
    public void verifySignupRequest(
            final UUID id, final VerifySignupRequestBody verifySignupRequestBody) {
        verifySignupRequest(id, verifySignupRequestBody, RequestOptions.none());
    }

    /**
     * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
     * (invalid/expired code) — never confirming or denying whether a given id/email exists beyond
     * what the caller already knows (they hold the id returned by the create call).
     *
     * @param id the {@code id} path parameter
     * @param verifySignupRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void verifySignupRequest(
            final UUID id,
            final VerifySignupRequestBody verifySignupRequestBody,
            final RequestOptions requestOptions) {
        exchangeVerifySignupRequest(id, verifySignupRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeVerifySignupRequest(
            final UUID id,
            final VerifySignupRequestBody verifySignupRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(verifySignupRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/signup-requests")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("verify")
                        .build();
        return client.withSecurity(List.of())
                .call("POST", url)
                .json(verifySignupRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
         * (invalid/expired code) — never confirming or denying whether a given id/email exists
         * beyond what the caller already knows (they hold the id returned by the create call).
         *
         * @param id the {@code id} path parameter
         * @param verifySignupRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> verifySignupRequest(
                final UUID id, final VerifySignupRequestBody verifySignupRequestBody) {
            return verifySignupRequest(id, verifySignupRequestBody, RequestOptions.none());
        }

        /**
         * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
         * (invalid/expired code) — never confirming or denying whether a given id/email exists
         * beyond what the caller already knows (they hold the id returned by the create call).
         *
         * @param id the {@code id} path parameter
         * @param verifySignupRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> verifySignupRequest(
                final UUID id,
                final VerifySignupRequestBody verifySignupRequestBody,
                final RequestOptions requestOptions) {
            return VerifySignupRequest.this
                    .exchangeVerifySignupRequest(id, verifySignupRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
