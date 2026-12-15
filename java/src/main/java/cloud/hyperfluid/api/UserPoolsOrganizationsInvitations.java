// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.Invitation;
import cloud.hyperfluid.models.InvitationCreate;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code user_pools.organizations.invitations} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class UserPoolsOrganizationsInvitations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UserPoolsOrganizationsInvitations(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body
     */
    public List<Invitation> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return list(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Invitation> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, poolName, orgId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Invitation>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .addPathSegments("invitations")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Invitation>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationCreate the request body
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final InvitationCreate invitationCreate) {
        create(organizationId, harborId, poolName, orgId, invitationCreate, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationCreate the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final InvitationCreate invitationCreate,
            final RequestOptions requestOptions) {
        exchangeCreate(organizationId, harborId, poolName, orgId, invitationCreate, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final InvitationCreate invitationCreate,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(invitationCreate, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .addPathSegments("invitations")
                        .build();
        return client.call("POST", url)
                .json(invitationCreate)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String invitationId) {
        delete(organizationId, harborId, poolName, orgId, invitationId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String invitationId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, poolName, orgId, invitationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String invitationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .addPathSegments("invitations")
                        .addPathSegment(Utils.pathSegment("invitation_id", invitationId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Invitation>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return list(organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Invitation>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsInvitations.this
                    .exchangeList(organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationCreate the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final InvitationCreate invitationCreate) {
            return create(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    invitationCreate,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationCreate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final InvitationCreate invitationCreate,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsInvitations.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            invitationCreate,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String invitationId) {
            return delete(
                    organizationId, harborId, poolName, orgId, invitationId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String invitationId,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsInvitations.this
                    .exchangeDelete(
                            organizationId, harborId, poolName, orgId, invitationId, requestOptions)
                    .sendRaw();
        }
    }
}
