// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InvitationLink;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code create_invitation_link} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CreateInvitationLink {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreateInvitationLink(HyperfluidHttpClient client) {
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
     * Mint a shareable link for an existing invitation, for an invitee who can't receive the email.
     * Nothing is sent. The invitation gets a new token, so any link emailed or copied before stops
     * working.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body
     */
    public InvitationLink createInvitationLink(final UUID organizationId, final UUID invitationId) {
        return createInvitationLink(organizationId, invitationId, RequestOptions.none());
    }

    /**
     * Mint a shareable link for an existing invitation, for an invitee who can't receive the email.
     * Nothing is sent. The invitation gets a new token, so any link emailed or copied before stops
     * working.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public InvitationLink createInvitationLink(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return exchangeCreateInvitationLink(organizationId, invitationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<InvitationLink> exchangeCreateInvitationLink(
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
                        .addPathSegments("link")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(InvitationLink.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Mint a shareable link for an existing invitation, for an invitee who can't receive the
         * email. Nothing is sent. The invitation gets a new token, so any link emailed or copied
         * before stops working.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<InvitationLink> createInvitationLink(
                final UUID organizationId, final UUID invitationId) {
            return createInvitationLink(organizationId, invitationId, RequestOptions.none());
        }

        /**
         * Mint a shareable link for an existing invitation, for an invitee who can't receive the
         * email. Nothing is sent. The invitation gets a new token, so any link emailed or copied
         * before stops working.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<InvitationLink> createInvitationLink(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return CreateInvitationLink.this
                    .exchangeCreateInvitationLink(organizationId, invitationId, requestOptions)
                    .sendRaw();
        }
    }
}
