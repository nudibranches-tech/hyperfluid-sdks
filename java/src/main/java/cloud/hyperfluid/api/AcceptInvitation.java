// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AcceptInvitationBody;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code accept_invitation} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AcceptInvitation {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AcceptInvitation(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/invitations/{token}/accept}.
     *
     * @param token the {@code token} path parameter
     * @param acceptInvitationBody the request body, or null
     */
    public void acceptInvitation(
            final String token, final AcceptInvitationBody acceptInvitationBody) {
        acceptInvitation(token, acceptInvitationBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/accept}.
     *
     * @param token the {@code token} path parameter
     * @param acceptInvitationBody the request body, or null
     * @param requestOptions headers, timeout and retries of this call
     */
    public void acceptInvitation(
            final String token,
            final AcceptInvitationBody acceptInvitationBody,
            final RequestOptions requestOptions) {
        exchangeAcceptInvitation(token, acceptInvitationBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAcceptInvitation(
            final String token,
            final AcceptInvitationBody acceptInvitationBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/invitations")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .addPathSegments("accept")
                        .build();
        return client.call("POST", url)
                .json(acceptInvitationBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/invitations/{token}/accept}.
         *
         * @param token the {@code token} path parameter
         * @param acceptInvitationBody the request body, or null
         * @return the status, headers and body
         */
        public ApiResponse<Void> acceptInvitation(
                final String token, final AcceptInvitationBody acceptInvitationBody) {
            return acceptInvitation(token, acceptInvitationBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/accept}.
         *
         * @param token the {@code token} path parameter
         * @param acceptInvitationBody the request body, or null
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> acceptInvitation(
                final String token,
                final AcceptInvitationBody acceptInvitationBody,
                final RequestOptions requestOptions) {
            return AcceptInvitation.this
                    .exchangeAcceptInvitation(token, acceptInvitationBody, requestOptions)
                    .sendRaw();
        }
    }
}
