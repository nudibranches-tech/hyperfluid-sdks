// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InvitationAccessRequest;
import cloud.hyperfluid.models.UpdatedInvitationAccess;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code update_invitation_access} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class UpdateInvitationAccess {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UpdateInvitationAccess(HyperfluidHttpClient client) {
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
     * Replaces the whole access of a pending invitation. Rows that stay keep their author; removing
     * a row is always allowed, adding one needs the rights to give it. A legacy invitation becomes
     * explicit: the list sent is all it will give from then on.
     *
     * <p>Widening a <code>link</code> invitation (a row, an environment or a group added) replaces
     * its token: the old link stops working, and <code>invite_url</code> carries the new one when
     * the editor may hand out every row, otherwise it is <code>null</code> and <code>token_rotated
     * </code> is true.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param invitationAccessRequest the request body
     * @return the response body
     */
    public UpdatedInvitationAccess updateOrganizationInvitationAccess(
            final UUID organizationId,
            final UUID invitationId,
            final InvitationAccessRequest invitationAccessRequest) {
        return updateOrganizationInvitationAccess(
                organizationId, invitationId, invitationAccessRequest, RequestOptions.none());
    }

    /**
     * Replaces the whole access of a pending invitation. Rows that stay keep their author; removing
     * a row is always allowed, adding one needs the rights to give it. A legacy invitation becomes
     * explicit: the list sent is all it will give from then on.
     *
     * <p>Widening a <code>link</code> invitation (a row, an environment or a group added) replaces
     * its token: the old link stops working, and <code>invite_url</code> carries the new one when
     * the editor may hand out every row, otherwise it is <code>null</code> and <code>token_rotated
     * </code> is true.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param invitationAccessRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UpdatedInvitationAccess updateOrganizationInvitationAccess(
            final UUID organizationId,
            final UUID invitationId,
            final InvitationAccessRequest invitationAccessRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationInvitationAccess(
                        organizationId, invitationId, invitationAccessRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<UpdatedInvitationAccess>
            exchangeUpdateOrganizationInvitationAccess(
                    final UUID organizationId,
                    final UUID invitationId,
                    final InvitationAccessRequest invitationAccessRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(invitationId, "invitation_id");
        Objects.requireNonNull(invitationAccessRequest, "body");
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
        return client.call("PUT", url)
                .json(invitationAccessRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(UpdatedInvitationAccess.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Replaces the whole access of a pending invitation. Rows that stay keep their author;
         * removing a row is always allowed, adding one needs the rights to give it. A legacy
         * invitation becomes explicit: the list sent is all it will give from then on.
         *
         * <p>Widening a <code>link</code> invitation (a row, an environment or a group added)
         * replaces its token: the old link stops working, and <code>invite_url</code> carries the
         * new one when the editor may hand out every row, otherwise it is <code>null</code> and
         * <code>token_rotated</code> is true.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param invitationAccessRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<UpdatedInvitationAccess> updateOrganizationInvitationAccess(
                final UUID organizationId,
                final UUID invitationId,
                final InvitationAccessRequest invitationAccessRequest) {
            return updateOrganizationInvitationAccess(
                    organizationId, invitationId, invitationAccessRequest, RequestOptions.none());
        }

        /**
         * Replaces the whole access of a pending invitation. Rows that stay keep their author;
         * removing a row is always allowed, adding one needs the rights to give it. A legacy
         * invitation becomes explicit: the list sent is all it will give from then on.
         *
         * <p>Widening a <code>link</code> invitation (a row, an environment or a group added)
         * replaces its token: the old link stops working, and <code>invite_url</code> carries the
         * new one when the editor may hand out every row, otherwise it is <code>null</code> and
         * <code>token_rotated</code> is true.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param invitationAccessRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UpdatedInvitationAccess> updateOrganizationInvitationAccess(
                final UUID organizationId,
                final UUID invitationId,
                final InvitationAccessRequest invitationAccessRequest,
                final RequestOptions requestOptions) {
            return UpdateInvitationAccess.this
                    .exchangeUpdateOrganizationInvitationAccess(
                            organizationId, invitationId, invitationAccessRequest, requestOptions)
                    .sendRaw();
        }
    }
}
