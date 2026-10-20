// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InvitationIdentityProvider;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code list_identity_providers} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ListIdentityProviders {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ListIdentityProviders(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/invitations/{token}/identity-providers}.
     *
     * @param token the {@code token} path parameter
     * @return the response body
     */
    public List<InvitationIdentityProvider> listInvitationIdentityProviders(final String token) {
        return listInvitationIdentityProviders(token, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/invitations/{token}/identity-providers}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<InvitationIdentityProvider> listInvitationIdentityProviders(
            final String token, final RequestOptions requestOptions) {
        return exchangeListInvitationIdentityProviders(token, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<InvitationIdentityProvider>>
            exchangeListInvitationIdentityProviders(
                    final String token, final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/invitations")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .addPathSegments("identity-providers")
                        .build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<InvitationIdentityProvider>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/invitations/{token}/identity-providers}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<InvitationIdentityProvider>> listInvitationIdentityProviders(
                final String token) {
            return listInvitationIdentityProviders(token, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/invitations/{token}/identity-providers}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<InvitationIdentityProvider>> listInvitationIdentityProviders(
                final String token, final RequestOptions requestOptions) {
            return ListIdentityProviders.this
                    .exchangeListInvitationIdentityProviders(token, requestOptions)
                    .sendRaw();
        }
    }
}
