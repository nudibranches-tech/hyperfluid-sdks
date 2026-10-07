// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code revoke_invitation} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RevokeInvitation {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RevokeInvitation(HyperfluidHttpClient client) {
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
     * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     */
    public void revokeInvitation(final UUID organizationId, final UUID invitationId) {
        revokeInvitation(organizationId, invitationId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void revokeInvitation(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        exchangeRevokeInvitation(organizationId, invitationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRevokeInvitation(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(invitationId, "invitation_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("invitations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "invitation_id",
                                        Utils.encodePathParam(
                                                "invitation_id", invitationId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeInvitation(
                final UUID organizationId, final UUID invitationId) {
            return revokeInvitation(organizationId, invitationId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeInvitation(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return RevokeInvitation.this
                    .exchangeRevokeInvitation(organizationId, invitationId, requestOptions)
                    .sendRaw();
        }
    }
}
