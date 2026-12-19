// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrganizationInvitation;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code resend_invitation} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ResendInvitation {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ResendInvitation(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body
     */
    public OrganizationInvitation resendOrganizationInvitation(
            final UUID organizationId, final UUID invitationId) {
        return resendOrganizationInvitation(organizationId, invitationId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationInvitation resendOrganizationInvitation(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return exchangeResendOrganizationInvitation(organizationId, invitationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrganizationInvitation> exchangeResendOrganizationInvitation(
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
                        .addPathSegments("resend")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(OrganizationInvitation.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationInvitation> resendOrganizationInvitation(
                final UUID organizationId, final UUID invitationId) {
            return resendOrganizationInvitation(
                    organizationId, invitationId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationInvitation> resendOrganizationInvitation(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return ResendInvitation.this
                    .exchangeResendOrganizationInvitation(
                            organizationId, invitationId, requestOptions)
                    .sendRaw();
        }
    }
}
