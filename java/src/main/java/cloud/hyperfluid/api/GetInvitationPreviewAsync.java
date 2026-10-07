// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InvitationPreview;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code get_invitation_preview} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class GetInvitationPreviewAsync {
    private final GetInvitationPreview sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public GetInvitationPreviewAsync(GetInvitationPreview sync) {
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
     * {@code GET /api/v1/invitations/{token}/preview}.
     *
     * @param token the {@code token} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InvitationPreview> previewInvitation(final String token) {
        return previewInvitation(token, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/invitations/{token}/preview}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InvitationPreview> previewInvitation(
            final String token, final RequestOptions requestOptions) {
        return sync.exchangePreviewInvitation(token, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/invitations/{token}/preview}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvitationPreview>> previewInvitation(
                final String token) {
            return previewInvitation(token, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/invitations/{token}/preview}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvitationPreview>> previewInvitation(
                final String token, final RequestOptions requestOptions) {
            return sync.exchangePreviewInvitation(token, requestOptions).sendRawAsync();
        }
    }
}
