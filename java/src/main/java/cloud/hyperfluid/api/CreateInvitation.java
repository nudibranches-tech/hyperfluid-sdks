// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateInvitationRequest;
import cloud.hyperfluid.models.IssuedInvitation;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code create_invitation} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CreateInvitation {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreateInvitation(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/organizations/{organization_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createInvitationRequest the request body
     * @return the response body
     */
    public IssuedInvitation createOrganizationInvitation(
            final UUID organizationId, final CreateInvitationRequest createInvitationRequest) {
        return createOrganizationInvitation(
                organizationId, createInvitationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createInvitationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IssuedInvitation createOrganizationInvitation(
            final UUID organizationId,
            final CreateInvitationRequest createInvitationRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationInvitation(
                        organizationId, createInvitationRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IssuedInvitation> exchangeCreateOrganizationInvitation(
            final UUID organizationId,
            final CreateInvitationRequest createInvitationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createInvitationRequest, "body");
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
                        .build();
        return client.call("POST", url)
                .json(createInvitationRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(IssuedInvitation.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createInvitationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IssuedInvitation> createOrganizationInvitation(
                final UUID organizationId, final CreateInvitationRequest createInvitationRequest) {
            return createOrganizationInvitation(
                    organizationId, createInvitationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createInvitationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IssuedInvitation> createOrganizationInvitation(
                final UUID organizationId,
                final CreateInvitationRequest createInvitationRequest,
                final RequestOptions requestOptions) {
            return CreateInvitation.this
                    .exchangeCreateOrganizationInvitation(
                            organizationId, createInvitationRequest, requestOptions)
                    .sendRaw();
        }
    }
}
