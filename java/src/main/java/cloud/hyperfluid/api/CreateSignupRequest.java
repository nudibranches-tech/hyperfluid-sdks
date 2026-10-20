// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.CreateSignupRequestBody;
import cloud.hyperfluid.models.CreateSignupRequestResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code create_signup_request} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CreateSignupRequest {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreateSignupRequest(HyperfluidHttpClient client) {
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
     * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email verification
     * code; the id returned here is used by <code>/signup-requests/{id}/verify</code>.
     *
     * @param createSignupRequestBody the request body
     * @return the response body
     */
    public CreateSignupRequestResponse createSignupRequest(
            final CreateSignupRequestBody createSignupRequestBody) {
        return createSignupRequest(createSignupRequestBody, RequestOptions.none());
    }

    /**
     * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email verification
     * code; the id returned here is used by <code>/signup-requests/{id}/verify</code>.
     *
     * @param createSignupRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreateSignupRequestResponse createSignupRequest(
            final CreateSignupRequestBody createSignupRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateSignupRequest(createSignupRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CreateSignupRequestResponse> exchangeCreateSignupRequest(
            final CreateSignupRequestBody createSignupRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createSignupRequestBody, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/signup-requests").build();
        return client.withSecurity(List.of())
                .call("POST", url)
                .json(createSignupRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(CreateSignupRequestResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email
         * verification code; the id returned here is used by <code>/signup-requests/{id}/verify
         * </code>.
         *
         * @param createSignupRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreateSignupRequestResponse> createSignupRequest(
                final CreateSignupRequestBody createSignupRequestBody) {
            return createSignupRequest(createSignupRequestBody, RequestOptions.none());
        }

        /**
         * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email
         * verification code; the id returned here is used by <code>/signup-requests/{id}/verify
         * </code>.
         *
         * @param createSignupRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreateSignupRequestResponse> createSignupRequest(
                final CreateSignupRequestBody createSignupRequestBody,
                final RequestOptions requestOptions) {
            return CreateSignupRequest.this
                    .exchangeCreateSignupRequest(createSignupRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
