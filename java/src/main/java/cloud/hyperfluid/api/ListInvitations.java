// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrganizationInvitation;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code list_invitations} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ListInvitations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ListInvitations(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<OrganizationInvitation> listOrganizationInvitations(final UUID organizationId) {
        return listOrganizationInvitations(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<OrganizationInvitation> listOrganizationInvitations(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationInvitations(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<OrganizationInvitation>> exchangeListOrganizationInvitations(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<OrganizationInvitation>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<OrganizationInvitation>> listOrganizationInvitations(
                final UUID organizationId) {
            return listOrganizationInvitations(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<OrganizationInvitation>> listOrganizationInvitations(
                final UUID organizationId, final RequestOptions requestOptions) {
            return ListInvitations.this
                    .exchangeListOrganizationInvitations(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
