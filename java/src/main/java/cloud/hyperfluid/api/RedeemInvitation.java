// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code redeem_invitation} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RedeemInvitation {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedeemInvitation(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/invitations/{token}/redeem}.
     *
     * @param token the {@code token} path parameter
     */
    public void redeemInvitation(final String token) {
        redeemInvitation(token, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/redeem}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void redeemInvitation(final String token, final RequestOptions requestOptions) {
        exchangeRedeemInvitation(token, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRedeemInvitation(
            final String token, final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/invitations")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .addPathSegments("redeem")
                        .build();
        return client.call("POST", url)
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
         * {@code POST /api/v1/invitations/{token}/redeem}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> redeemInvitation(final String token) {
            return redeemInvitation(token, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/redeem}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> redeemInvitation(
                final String token, final RequestOptions requestOptions) {
            return RedeemInvitation.this.exchangeRedeemInvitation(token, requestOptions).sendRaw();
        }
    }
}
