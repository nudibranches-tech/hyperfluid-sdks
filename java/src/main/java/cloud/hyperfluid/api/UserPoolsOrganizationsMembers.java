// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.MemberAdd;
import cloud.hyperfluid.models.MemberRoles;
import cloud.hyperfluid.models.PageMember;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code user_pools.organizations.members} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class UserPoolsOrganizationsMembers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UserPoolsOrganizationsMembers(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body
     */
    public PageMember list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return list(
                organizationId,
                harborId,
                poolName,
                orgId,
                UserPoolsOrganizationsMembersListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PageMember list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final UserPoolsOrganizationsMembersListOptions options) {
        return list(organizationId, harborId, poolName, orgId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PageMember list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                poolName,
                orgId,
                UserPoolsOrganizationsMembersListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PageMember list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final UserPoolsOrganizationsMembersListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, poolName, orgId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PageMember> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final UserPoolsOrganizationsMembersListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("members");
        String value1 = options.search().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("search", value1);
        }
        Integer value2 = options.first().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("first", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.max().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("max", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PageMember.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param memberAdd the request body
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final MemberAdd memberAdd) {
        create(organizationId, harborId, poolName, orgId, memberAdd, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param memberAdd the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final MemberAdd memberAdd,
            final RequestOptions requestOptions) {
        exchangeCreate(organizationId, harborId, poolName, orgId, memberAdd, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final MemberAdd memberAdd,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(memberAdd, "body");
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
                        .addPathSegments("members")
                        .build();
        return client.call("POST", url)
                .json(memberAdd)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId) {
        delete(organizationId, harborId, poolName, orgId, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, poolName, orgId, userId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("members")
                        .addPathSegment(Utils.pathSegment("user_id", userId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param memberRoles the request body
     */
    public void updateRoles(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final MemberRoles memberRoles) {
        updateRoles(
                organizationId,
                harborId,
                poolName,
                orgId,
                userId,
                memberRoles,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param memberRoles the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateRoles(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final MemberRoles memberRoles,
            final RequestOptions requestOptions) {
        exchangeUpdateRoles(
                        organizationId,
                        harborId,
                        poolName,
                        orgId,
                        userId,
                        memberRoles,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateRoles(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final MemberRoles memberRoles,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(memberRoles, "body");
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
                        .addPathSegments("members")
                        .addPathSegment(Utils.pathSegment("user_id", userId))
                        .addPathSegments("roles")
                        .build();
        return client.call("PUT", url)
                .json(memberRoles)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PageMember> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    UserPoolsOrganizationsMembersListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PageMember> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final UserPoolsOrganizationsMembersListOptions options) {
            return list(organizationId, harborId, poolName, orgId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PageMember> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    UserPoolsOrganizationsMembersListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PageMember> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final UserPoolsOrganizationsMembersListOptions options,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsMembers.this
                    .exchangeList(
                            organizationId, harborId, poolName, orgId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param memberAdd the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final MemberAdd memberAdd) {
            return create(
                    organizationId, harborId, poolName, orgId, memberAdd, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param memberAdd the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final MemberAdd memberAdd,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsMembers.this
                    .exchangeCreate(
                            organizationId, harborId, poolName, orgId, memberAdd, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId) {
            return delete(organizationId, harborId, poolName, orgId, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsMembers.this
                    .exchangeDelete(
                            organizationId, harborId, poolName, orgId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param memberRoles the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateRoles(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId,
                final MemberRoles memberRoles) {
            return updateRoles(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    userId,
                    memberRoles,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param memberRoles the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateRoles(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId,
                final MemberRoles memberRoles,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizationsMembers.this
                    .exchangeUpdateRoles(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            userId,
                            memberRoles,
                            requestOptions)
                    .sendRaw();
        }
    }
}
