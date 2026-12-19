// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InvitationAccessView;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code get_invitation_access} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class GetInvitationAccess {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public GetInvitationAccess(HyperfluidHttpClient client) {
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
     * What an invitation will give, whole: every environment of every role, with its id, name and
     * slug, and every group. A legacy invitation shows its <code>role_id</code> as one
     * organization-wide row.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body
     */
    public InvitationAccessView retrieveOrganizationInvitationAccess(
            final UUID organizationId, final UUID invitationId) {
        return retrieveOrganizationInvitationAccess(
                organizationId, invitationId, RequestOptions.none());
    }

    /**
     * What an invitation will give, whole: every environment of every role, with its id, name and
     * slug, and every group. A legacy invitation shows its <code>role_id</code> as one
     * organization-wide row.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public InvitationAccessView retrieveOrganizationInvitationAccess(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationInvitationAccess(
                        organizationId, invitationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<InvitationAccessView>
            exchangeRetrieveOrganizationInvitationAccess(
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
                        .addPathSegments("access")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(InvitationAccessView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What an invitation will give, whole: every environment of every role, with its id, name
         * and slug, and every group. A legacy invitation shows its <code>role_id</code> as one
         * organization-wide row.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<InvitationAccessView> retrieveOrganizationInvitationAccess(
                final UUID organizationId, final UUID invitationId) {
            return retrieveOrganizationInvitationAccess(
                    organizationId, invitationId, RequestOptions.none());
        }

        /**
         * What an invitation will give, whole: every environment of every role, with its id, name
         * and slug, and every group. A legacy invitation shows its <code>role_id</code> as one
         * organization-wide row.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<InvitationAccessView> retrieveOrganizationInvitationAccess(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return GetInvitationAccess.this
                    .exchangeRetrieveOrganizationInvitationAccess(
                            organizationId, invitationId, requestOptions)
                    .sendRaw();
        }
    }
}
