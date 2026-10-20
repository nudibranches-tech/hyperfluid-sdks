// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InvitationPreview;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code get_invitation_preview} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class GetInvitationPreview {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public GetInvitationPreview(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/invitations/{token}/preview}.
     *
     * @param token the {@code token} path parameter
     * @return the response body
     */
    public InvitationPreview previewInvitation(final String token) {
        return previewInvitation(token, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/invitations/{token}/preview}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public InvitationPreview previewInvitation(
            final String token, final RequestOptions requestOptions) {
        return exchangePreviewInvitation(token, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<InvitationPreview> exchangePreviewInvitation(
            final String token, final RequestOptions requestOptions) {
        Objects.requireNonNull(token, "token");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/invitations")
                        .addPathSegment(Utils.pathSegment("token", token))
                        .addPathSegments("preview")
                        .build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(InvitationPreview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/invitations/{token}/preview}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<InvitationPreview> previewInvitation(final String token) {
            return previewInvitation(token, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/invitations/{token}/preview}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<InvitationPreview> previewInvitation(
                final String token, final RequestOptions requestOptions) {
            return GetInvitationPreview.this
                    .exchangePreviewInvitation(token, requestOptions)
                    .sendRaw();
        }
    }
}
