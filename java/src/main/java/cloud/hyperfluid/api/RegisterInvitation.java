// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RegisterInvitationRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code register_invitation} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RegisterInvitation {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegisterInvitation(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/invitations/{token}/register}.
     *
     * @param token the {@code token} path parameter
     * @param registerInvitationRequest the request body
     */
    public void registerInvitation(
            final String token, final RegisterInvitationRequest registerInvitationRequest) {
        registerInvitation(token, registerInvitationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/register}.
     *
     * @param token the {@code token} path parameter
     * @param registerInvitationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void registerInvitation(
            final String token,
            final RegisterInvitationRequest registerInvitationRequest,
            final RequestOptions requestOptions) {
        exchangeRegisterInvitation(token, registerInvitationRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRegisterInvitation(
            final String token,
            final RegisterInvitationRequest registerInvitationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        Objects.requireNonNull(registerInvitationRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/invitations")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .addPathSegments("register")
                        .build();
        return client.withSecurity(List.of())
                .call("POST", url)
                .json(registerInvitationRequest)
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
         * {@code POST /api/v1/invitations/{token}/register}.
         *
         * @param token the {@code token} path parameter
         * @param registerInvitationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> registerInvitation(
                final String token, final RegisterInvitationRequest registerInvitationRequest) {
            return registerInvitation(token, registerInvitationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/register}.
         *
         * @param token the {@code token} path parameter
         * @param registerInvitationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> registerInvitation(
                final String token,
                final RegisterInvitationRequest registerInvitationRequest,
                final RequestOptions requestOptions) {
            return RegisterInvitation.this
                    .exchangeRegisterInvitation(token, registerInvitationRequest, requestOptions)
                    .sendRaw();
        }
    }
}
