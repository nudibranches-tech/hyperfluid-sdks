// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AccessBinding;
import cloud.hyperfluid.models.AccessCheckRequestBody;
import cloud.hyperfluid.models.AccessCheckResult;
import cloud.hyperfluid.models.AddGroupMemberRequestBody;
import cloud.hyperfluid.models.CreateGrantRequestBody;
import cloud.hyperfluid.models.CreateGroupRequestBody;
import cloud.hyperfluid.models.CreateOrganizationPolicyRequestBody;
import cloud.hyperfluid.models.CreateRoleRequestBody;
import cloud.hyperfluid.models.Grant;
import cloud.hyperfluid.models.Group;
import cloud.hyperfluid.models.GroupMember;
import cloud.hyperfluid.models.ListRolesResponseData;
import cloud.hyperfluid.models.MemberRoleBinding;
import cloud.hyperfluid.models.OrganizationPolicy;
import cloud.hyperfluid.models.PermissionCatalogEntry;
import cloud.hyperfluid.models.ResolvedGrant;
import cloud.hyperfluid.models.ResourceFamily;
import cloud.hyperfluid.models.Role;
import cloud.hyperfluid.models.RoleChangePreview;
import cloud.hyperfluid.models.SetRolePermissionsRequestBody;
import cloud.hyperfluid.models.UpdateGroupRequestBody;
import cloud.hyperfluid.models.UpdateRoleRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code authorization} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Authorization {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Authorization(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param scopePath the {@code scope_path} required parameter
     * @return the response body
     */
    public List<AccessBinding> listOrganizationAccess(
            final UUID organizationId, final String scopePath) {
        return listOrganizationAccess(
                organizationId,
                scopePath,
                AuthorizationListOrganizationAccessOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param scopePath the {@code scope_path} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<AccessBinding> listOrganizationAccess(
            final UUID organizationId,
            final String scopePath,
            final AuthorizationListOrganizationAccessOptions options) {
        return listOrganizationAccess(organizationId, scopePath, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param scopePath the {@code scope_path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AccessBinding> listOrganizationAccess(
            final UUID organizationId,
            final String scopePath,
            final RequestOptions requestOptions) {
        return listOrganizationAccess(
                organizationId,
                scopePath,
                AuthorizationListOrganizationAccessOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param scopePath the {@code scope_path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AccessBinding> listOrganizationAccess(
            final UUID organizationId,
            final String scopePath,
            final AuthorizationListOrganizationAccessOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationAccess(organizationId, scopePath, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<AccessBinding>> exchangeListOrganizationAccess(
            final UUID organizationId,
            final String scopePath,
            final AuthorizationListOrganizationAccessOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(scopePath, "scope_path");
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
                        .addPathSegments("access");
        url.addQueryParameter("scope_path", scopePath);
        Boolean value2 = options.includeInherited().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("include_inherited", Utils.serializeQueryParam(value2));
        }
        Boolean value3 = options.includeDescendants().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("include_descendants", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AccessBinding>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/access/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param accessCheckRequestBody the request body
     * @return the response body
     */
    public List<AccessCheckResult> checkAccess(
            final UUID organizationId, final AccessCheckRequestBody accessCheckRequestBody) {
        return checkAccess(organizationId, accessCheckRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/access/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param accessCheckRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AccessCheckResult> checkAccess(
            final UUID organizationId,
            final AccessCheckRequestBody accessCheckRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCheckAccess(organizationId, accessCheckRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AccessCheckResult>> exchangeCheckAccess(
            final UUID organizationId,
            final AccessCheckRequestBody accessCheckRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(accessCheckRequestBody, "body");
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
                        .addPathSegments("access/check")
                        .build();
        return client.call("POST", url)
                .json(accessCheckRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AccessCheckResult>>() {});
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param grantId the {@code grant_id} path parameter
     */
    public void deleteOrganizationGrant(final UUID organizationId, final UUID grantId) {
        deleteOrganizationGrant(organizationId, grantId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param grantId the {@code grant_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationGrant(
            final UUID organizationId, final UUID grantId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationGrant(organizationId, grantId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationGrant(
            final UUID organizationId, final UUID grantId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(grantId, "grant_id");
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
                        .addPathSegments("grants")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "grant_id",
                                        Utils.encodePathParam(
                                                "grant_id", grantId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<Group> listOrganizationGroups(final UUID organizationId) {
        return listOrganizationGroups(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Group> listOrganizationGroups(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationGroups(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Group>> exchangeListOrganizationGroups(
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
                        .addPathSegments("groups")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Group>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createGroupRequestBody the request body
     * @return the response body
     */
    public Group createOrganizationGroup(
            final UUID organizationId, final CreateGroupRequestBody createGroupRequestBody) {
        return createOrganizationGroup(
                organizationId, createGroupRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createGroupRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Group createOrganizationGroup(
            final UUID organizationId,
            final CreateGroupRequestBody createGroupRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationGroup(
                        organizationId, createGroupRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Group> exchangeCreateOrganizationGroup(
            final UUID organizationId,
            final CreateGroupRequestBody createGroupRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createGroupRequestBody, "body");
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
                        .addPathSegments("groups")
                        .build();
        return client.call("POST", url)
                .json(createGroupRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(Group.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body
     */
    public Group retrieveOrganizationGroup(final UUID organizationId, final UUID groupId) {
        return retrieveOrganizationGroup(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Group retrieveOrganizationGroup(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationGroup(organizationId, groupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Group> exchangeRetrieveOrganizationGroup(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Group.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param updateGroupRequestBody the request body
     * @return the response body
     */
    public Group updateOrganizationGroup(
            final UUID organizationId,
            final UUID groupId,
            final UpdateGroupRequestBody updateGroupRequestBody) {
        return updateOrganizationGroup(
                organizationId, groupId, updateGroupRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param updateGroupRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Group updateOrganizationGroup(
            final UUID organizationId,
            final UUID groupId,
            final UpdateGroupRequestBody updateGroupRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationGroup(
                        organizationId, groupId, updateGroupRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Group> exchangeUpdateOrganizationGroup(
            final UUID organizationId,
            final UUID groupId,
            final UpdateGroupRequestBody updateGroupRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(updateGroupRequestBody, "body");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateGroupRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Group.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     */
    public void deleteOrganizationGroup(final UUID organizationId, final UUID groupId) {
        deleteOrganizationGroup(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationGroup(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationGroup(organizationId, groupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationGroup(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body
     */
    public List<Grant> listOrganizationGroupGrants(final UUID organizationId, final UUID groupId) {
        return listOrganizationGroupGrants(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Grant> listOrganizationGroupGrants(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return exchangeListOrganizationGroupGrants(organizationId, groupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Grant>> exchangeListOrganizationGroupGrants(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("grants")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Grant>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param createGrantRequestBody the request body
     * @return the response body
     */
    public Grant createOrganizationGroupGrant(
            final UUID organizationId,
            final UUID groupId,
            final CreateGrantRequestBody createGrantRequestBody) {
        return createOrganizationGroupGrant(
                organizationId, groupId, createGrantRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param createGrantRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Grant createOrganizationGroupGrant(
            final UUID organizationId,
            final UUID groupId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationGroupGrant(
                        organizationId, groupId, createGrantRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Grant> exchangeCreateOrganizationGroupGrant(
            final UUID organizationId,
            final UUID groupId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(createGrantRequestBody, "body");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("grants")
                        .build();
        return client.call("POST", url)
                .json(createGrantRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(Grant.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body
     */
    public List<GroupMember> listOrganizationGroupMembers(
            final UUID organizationId, final UUID groupId) {
        return listOrganizationGroupMembers(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<GroupMember> listOrganizationGroupMembers(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return exchangeListOrganizationGroupMembers(organizationId, groupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<GroupMember>> exchangeListOrganizationGroupMembers(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("members")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<GroupMember>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param addGroupMemberRequestBody the request body
     */
    public void createOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final AddGroupMemberRequestBody addGroupMemberRequestBody) {
        createOrganizationGroupMember(
                organizationId, groupId, addGroupMemberRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param addGroupMemberRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final AddGroupMemberRequestBody addGroupMemberRequestBody,
            final RequestOptions requestOptions) {
        exchangeCreateOrganizationGroupMember(
                        organizationId, groupId, addGroupMemberRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final AddGroupMemberRequestBody addGroupMemberRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(addGroupMemberRequestBody, "body");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("members")
                        .build();
        return client.call("POST", url)
                .json(addGroupMemberRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     */
    public void deleteOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final String principalType,
            final UUID principalId) {
        deleteOrganizationGroupMember(
                organizationId, groupId, principalType, principalId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationGroupMember(
                        organizationId, groupId, principalType, principalId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(principalType, "principal_type");
        Objects.requireNonNull(principalId, "principal_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("members")
                        .addPathSegment(Utils.pathSegment("principal_type", principalType))
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "principal_id",
                                        Utils.encodePathParam(
                                                "principal_id", principalId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     */
    public void updateOrganizationGroupRole(
            final UUID organizationId, final UUID groupId, final UUID roleId) {
        updateOrganizationGroupRole(
                organizationId,
                groupId,
                roleId,
                AuthorizationUpdateOrganizationGroupRoleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     */
    public void updateOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationGroupRoleOptions options) {
        updateOrganizationGroupRole(
                organizationId, groupId, roleId, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final RequestOptions requestOptions) {
        updateOrganizationGroupRole(
                organizationId,
                groupId,
                roleId,
                AuthorizationUpdateOrganizationGroupRoleOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationGroupRoleOptions options,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationGroupRole(
                        organizationId, groupId, roleId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationGroupRoleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(roleId, "role_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)));
        String value1 = options.scopePath().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope_path", value1);
        }
        UUID value2 = options.resourceUuid().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource_uuid", Utils.serializeQueryParam(value2));
        }
        String value3 = options.resourceType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource_type", value3);
        }
        return client.call("POST", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     */
    public void deleteOrganizationGroupRole(
            final UUID organizationId, final UUID groupId, final UUID roleId) {
        deleteOrganizationGroupRole(
                organizationId,
                groupId,
                roleId,
                AuthorizationDeleteOrganizationGroupRoleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     */
    public void deleteOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationGroupRoleOptions options) {
        deleteOrganizationGroupRole(
                organizationId, groupId, roleId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final RequestOptions requestOptions) {
        deleteOrganizationGroupRole(
                organizationId,
                groupId,
                roleId,
                AuthorizationDeleteOrganizationGroupRoleOptions.none(),
                requestOptions);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationGroupRoleOptions options,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationGroupRole(
                        organizationId, groupId, roleId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationGroupRoleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(roleId, "role_id");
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
                        .addPathSegments("groups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "group_id",
                                        Utils.encodePathParam(
                                                "group_id", groupId, "simple", false)))
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)));
        String value1 = options.scopePath().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope_path", value1);
        }
        UUID value2 = options.resourceUuid().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource_uuid", Utils.serializeQueryParam(value2));
        }
        String value3 = options.resourceType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource_type", value3);
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<OrganizationPolicy> listOrganizationOrganizationPolicies(
            final UUID organizationId) {
        return listOrganizationOrganizationPolicies(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<OrganizationPolicy> listOrganizationOrganizationPolicies(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationOrganizationPolicies(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<OrganizationPolicy>>
            exchangeListOrganizationOrganizationPolicies(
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
                        .addPathSegments("organization-policies")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<OrganizationPolicy>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createOrganizationPolicyRequestBody the request body
     * @return the response body
     */
    public OrganizationPolicy createOrganizationOrganizationPolicy(
            final UUID organizationId,
            final CreateOrganizationPolicyRequestBody createOrganizationPolicyRequestBody) {
        return createOrganizationOrganizationPolicy(
                organizationId, createOrganizationPolicyRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createOrganizationPolicyRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationPolicy createOrganizationOrganizationPolicy(
            final UUID organizationId,
            final CreateOrganizationPolicyRequestBody createOrganizationPolicyRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationOrganizationPolicy(
                        organizationId, createOrganizationPolicyRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrganizationPolicy> exchangeCreateOrganizationOrganizationPolicy(
            final UUID organizationId,
            final CreateOrganizationPolicyRequestBody createOrganizationPolicyRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createOrganizationPolicyRequestBody, "body");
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
                        .addPathSegments("organization-policies")
                        .build();
        return client.call("POST", url)
                .json(createOrganizationPolicyRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrganizationPolicy.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param policyId the {@code policy_id} path parameter
     */
    public void deleteOrganizationOrganizationPolicy(
            final UUID organizationId, final UUID policyId) {
        deleteOrganizationOrganizationPolicy(organizationId, policyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param policyId the {@code policy_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationOrganizationPolicy(
            final UUID organizationId, final UUID policyId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationOrganizationPolicy(organizationId, policyId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationOrganizationPolicy(
            final UUID organizationId, final UUID policyId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(policyId, "policy_id");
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
                        .addPathSegments("organization-policies")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "policy_id",
                                        Utils.encodePathParam(
                                                "policy_id", policyId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @return the response body
     */
    public List<Group> listOrganizationPrincipalGroups(
            final UUID organizationId, final String principalType, final UUID principalId) {
        return listOrganizationPrincipalGroups(
                organizationId, principalType, principalId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Group> listOrganizationPrincipalGroups(
            final UUID organizationId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationPrincipalGroups(
                        organizationId, principalType, principalId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<Group>> exchangeListOrganizationPrincipalGroups(
            final UUID organizationId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(principalType, "principal_type");
        Objects.requireNonNull(principalId, "principal_id");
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
                        .addPathSegments("principals")
                        .addPathSegment(Utils.pathSegment("principal_type", principalType))
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "principal_id",
                                        Utils.encodePathParam(
                                                "principal_id", principalId, "simple", false)))
                        .addPathSegments("groups")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Group>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @return the response body
     */
    public List<ResolvedGrant> listOrganizationPrincipalResolvedAccess(
            final UUID organizationId, final String principalType, final UUID principalId) {
        return listOrganizationPrincipalResolvedAccess(
                organizationId, principalType, principalId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ResolvedGrant> listOrganizationPrincipalResolvedAccess(
            final UUID organizationId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationPrincipalResolvedAccess(
                        organizationId, principalType, principalId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<ResolvedGrant>>
            exchangeListOrganizationPrincipalResolvedAccess(
                    final UUID organizationId,
                    final String principalType,
                    final UUID principalId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(principalType, "principal_type");
        Objects.requireNonNull(principalId, "principal_id");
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
                        .addPathSegments("principals")
                        .addPathSegment(Utils.pathSegment("principal_type", principalType))
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "principal_id",
                                        Utils.encodePathParam(
                                                "principal_id", principalId, "simple", false)))
                        .addPathSegments("resolved-access")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ResolvedGrant>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @return the response body
     */
    public RoleChangePreview previewRoleChange(final UUID organizationId, final UUID roleId) {
        return previewRoleChange(
                organizationId,
                roleId,
                AuthorizationPreviewRoleChangeOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public RoleChangePreview previewRoleChange(
            final UUID organizationId,
            final UUID roleId,
            final AuthorizationPreviewRoleChangeOptions options) {
        return previewRoleChange(organizationId, roleId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RoleChangePreview previewRoleChange(
            final UUID organizationId, final UUID roleId, final RequestOptions requestOptions) {
        return previewRoleChange(
                organizationId,
                roleId,
                AuthorizationPreviewRoleChangeOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RoleChangePreview previewRoleChange(
            final UUID organizationId,
            final UUID roleId,
            final AuthorizationPreviewRoleChangeOptions options,
            final RequestOptions requestOptions) {
        return exchangePreviewRoleChange(organizationId, roleId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RoleChangePreview> exchangePreviewRoleChange(
            final UUID organizationId,
            final UUID roleId,
            final AuthorizationPreviewRoleChangeOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(roleId, "role_id");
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
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .addPathSegments("change-preview");
        String value1 = options.add().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("add", value1);
        }
        String value2 = options.remove().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("remove", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(RoleChangePreview.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body
     */
    public List<Grant> listOrganizationServiceAccountGrants(
            final UUID organizationId, final UUID serviceAccountId) {
        return listOrganizationServiceAccountGrants(
                organizationId, serviceAccountId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Grant> listOrganizationServiceAccountGrants(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationServiceAccountGrants(
                        organizationId, serviceAccountId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<Grant>> exchangeListOrganizationServiceAccountGrants(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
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
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("grants")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Grant>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param createGrantRequestBody the request body
     * @return the response body
     */
    public Grant createOrganizationServiceAccountGrant(
            final UUID organizationId,
            final UUID serviceAccountId,
            final CreateGrantRequestBody createGrantRequestBody) {
        return createOrganizationServiceAccountGrant(
                organizationId, serviceAccountId, createGrantRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param createGrantRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Grant createOrganizationServiceAccountGrant(
            final UUID organizationId,
            final UUID serviceAccountId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationServiceAccountGrant(
                        organizationId, serviceAccountId, createGrantRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Grant> exchangeCreateOrganizationServiceAccountGrant(
            final UUID organizationId,
            final UUID serviceAccountId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(createGrantRequestBody, "body");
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
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("grants")
                        .build();
        return client.call("POST", url)
                .json(createGrantRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(Grant.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     */
    public void updateOrganizationServiceAccountRole(
            final UUID organizationId, final UUID serviceAccountId, final UUID roleId) {
        updateOrganizationServiceAccountRole(
                organizationId,
                serviceAccountId,
                roleId,
                AuthorizationUpdateOrganizationServiceAccountRoleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     */
    public void updateOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationServiceAccountRoleOptions options) {
        updateOrganizationServiceAccountRole(
                organizationId, serviceAccountId, roleId, options, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final RequestOptions requestOptions) {
        updateOrganizationServiceAccountRole(
                organizationId,
                serviceAccountId,
                roleId,
                AuthorizationUpdateOrganizationServiceAccountRoleOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationServiceAccountRoleOptions options,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationServiceAccountRole(
                        organizationId, serviceAccountId, roleId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationServiceAccountRoleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(roleId, "role_id");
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
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)));
        String value1 = options.scopePath().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope_path", value1);
        }
        UUID value2 = options.resourceUuid().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource_uuid", Utils.serializeQueryParam(value2));
        }
        String value3 = options.resourceType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource_type", value3);
        }
        return client.call("POST", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     */
    public void deleteOrganizationServiceAccountRole(
            final UUID organizationId, final UUID serviceAccountId, final UUID roleId) {
        deleteOrganizationServiceAccountRole(
                organizationId,
                serviceAccountId,
                roleId,
                AuthorizationDeleteOrganizationServiceAccountRoleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     */
    public void deleteOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationServiceAccountRoleOptions options) {
        deleteOrganizationServiceAccountRole(
                organizationId, serviceAccountId, roleId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final RequestOptions requestOptions) {
        deleteOrganizationServiceAccountRole(
                organizationId,
                serviceAccountId,
                roleId,
                AuthorizationDeleteOrganizationServiceAccountRoleOptions.none(),
                requestOptions);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationServiceAccountRoleOptions options,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationServiceAccountRole(
                        organizationId, serviceAccountId, roleId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationServiceAccountRoleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(roleId, "role_id");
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
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)));
        String value1 = options.scopePath().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope_path", value1);
        }
        UUID value2 = options.resourceUuid().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource_uuid", Utils.serializeQueryParam(value2));
        }
        String value3 = options.resourceType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource_type", value3);
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body
     */
    public List<Grant> listOrganizationUserGrants(final UUID organizationId, final UUID userId) {
        return listOrganizationUserGrants(organizationId, userId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Grant> listOrganizationUserGrants(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        return exchangeListOrganizationUserGrants(organizationId, userId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Grant>> exchangeListOrganizationUserGrants(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("grants")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Grant>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param createGrantRequestBody the request body
     * @return the response body
     */
    public Grant createOrganizationUserGrant(
            final UUID organizationId,
            final UUID userId,
            final CreateGrantRequestBody createGrantRequestBody) {
        return createOrganizationUserGrant(
                organizationId, userId, createGrantRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param createGrantRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Grant createOrganizationUserGrant(
            final UUID organizationId,
            final UUID userId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationUserGrant(
                        organizationId, userId, createGrantRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Grant> exchangeCreateOrganizationUserGrant(
            final UUID organizationId,
            final UUID userId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(createGrantRequestBody, "body");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("grants")
                        .build();
        return client.call("POST", url)
                .json(createGrantRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(Grant.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<MemberRoleBinding> listOrganizationUserRoleBindings(
            final UUID userId, final UUID organizationId) {
        return listOrganizationUserRoleBindings(userId, organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<MemberRoleBinding> listOrganizationUserRoleBindings(
            final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationUserRoleBindings(userId, organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<MemberRoleBinding>> exchangeListOrganizationUserRoleBindings(
            final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("role-bindings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<MemberRoleBinding>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<Role> listOrganizationUserRoles(final UUID userId, final UUID organizationId) {
        return listOrganizationUserRoles(userId, organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Role> listOrganizationUserRoles(
            final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationUserRoles(userId, organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Role>> exchangeListOrganizationUserRoles(
            final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("roles")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<Role>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     */
    public void updateOrganizationUserRole(
            final UUID userId, final UUID roleId, final UUID organizationId) {
        updateOrganizationUserRole(
                userId,
                roleId,
                organizationId,
                AuthorizationUpdateOrganizationUserRoleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     */
    public void updateOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationUpdateOrganizationUserRoleOptions options) {
        updateOrganizationUserRole(userId, roleId, organizationId, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final RequestOptions requestOptions) {
        updateOrganizationUserRole(
                userId,
                roleId,
                organizationId,
                AuthorizationUpdateOrganizationUserRoleOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationUpdateOrganizationUserRoleOptions options,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationUserRole(userId, roleId, organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationUpdateOrganizationUserRoleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(roleId, "role_id");
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)));
        String value1 = options.scopePath().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope_path", value1);
        }
        UUID value2 = options.resourceUuid().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource_uuid", Utils.serializeQueryParam(value2));
        }
        String value3 = options.resourceType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource_type", value3);
        }
        return client.call("POST", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     */
    public void deleteOrganizationUserRole(
            final UUID userId, final UUID roleId, final UUID organizationId) {
        deleteOrganizationUserRole(
                userId,
                roleId,
                organizationId,
                AuthorizationDeleteOrganizationUserRoleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     */
    public void deleteOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationDeleteOrganizationUserRoleOptions options) {
        deleteOrganizationUserRole(userId, roleId, organizationId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final RequestOptions requestOptions) {
        deleteOrganizationUserRole(
                userId,
                roleId,
                organizationId,
                AuthorizationDeleteOrganizationUserRoleOptions.none(),
                requestOptions);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationDeleteOrganizationUserRoleOptions options,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationUserRole(userId, roleId, organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationDeleteOrganizationUserRoleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(roleId, "role_id");
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)));
        String value1 = options.scopePath().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope_path", value1);
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/permissions}.
     *
     * @return the response body
     */
    public List<PermissionCatalogEntry> listPermissions() {
        return listPermissions(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/permissions}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PermissionCatalogEntry> listPermissions(final RequestOptions requestOptions) {
        return exchangeListPermissions(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PermissionCatalogEntry>> exchangeListPermissions(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/permissions").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<PermissionCatalogEntry>>() {});
    }

    /**
     * {@code GET /api/v1/resource-families}.
     *
     * @return the response body
     */
    public List<ResourceFamily> listResourceFamilies() {
        return listResourceFamilies(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/resource-families}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ResourceFamily> listResourceFamilies(final RequestOptions requestOptions) {
        return exchangeListResourceFamilies(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ResourceFamily>> exchangeListResourceFamilies(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/resource-families").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ResourceFamily>>() {});
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return the response body
     */
    public ListRolesResponseData listRoles(final UUID organizationId) {
        return listRoles(
                organizationId, AuthorizationListRolesOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ListRolesResponseData listRoles(
            final UUID organizationId, final AuthorizationListRolesOptions options) {
        return listRoles(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListRolesResponseData listRoles(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listRoles(organizationId, AuthorizationListRolesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListRolesResponseData listRoles(
            final UUID organizationId,
            final AuthorizationListRolesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListRoles(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListRolesResponseData> exchangeListRoles(
            final UUID organizationId,
            final AuthorizationListRolesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v1/roles");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        url.addQueryParameter("organization_id", Utils.serializeQueryParam(organizationId));
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ListRolesResponseData.class);
    }

    /**
     * {@code POST /api/v1/roles}.
     *
     * @param createRoleRequestBody the request body
     * @return the response body
     */
    public Role createRole(final CreateRoleRequestBody createRoleRequestBody) {
        return createRole(createRoleRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/roles}.
     *
     * @param createRoleRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Role createRole(
            final CreateRoleRequestBody createRoleRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateRole(createRoleRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Role> exchangeCreateRole(
            final CreateRoleRequestBody createRoleRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createRoleRequestBody, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/roles").build();
        return client.call("POST", url)
                .json(createRoleRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422", "500")
                .options(requestOptions)
                .returning(Role.class);
    }

    /**
     * {@code GET /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @return the response body
     */
    public Role retrieveRole(final UUID roleId) {
        return retrieveRole(roleId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Role retrieveRole(final UUID roleId, final RequestOptions requestOptions) {
        return exchangeRetrieveRole(roleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Role> exchangeRetrieveRole(
            final UUID roleId, final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(Role.class);
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param updateRoleRequestBody the request body
     * @return the response body
     */
    public Role updateRole(final UUID roleId, final UpdateRoleRequestBody updateRoleRequestBody) {
        return updateRole(roleId, updateRoleRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param updateRoleRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Role updateRole(
            final UUID roleId,
            final UpdateRoleRequestBody updateRoleRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateRole(roleId, updateRoleRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Role> exchangeUpdateRole(
            final UUID roleId,
            final UpdateRoleRequestBody updateRoleRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        Objects.requireNonNull(updateRoleRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateRoleRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(Role.class);
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     */
    public void deleteRole(final UUID roleId) {
        deleteRole(roleId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteRole(final UUID roleId, final RequestOptions requestOptions) {
        exchangeDeleteRole(roleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteRole(
            final UUID roleId, final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @return the response body
     */
    public List<PermissionCatalogEntry> listRolePermissions(final UUID roleId) {
        return listRolePermissions(roleId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PermissionCatalogEntry> listRolePermissions(
            final UUID roleId, final RequestOptions requestOptions) {
        return exchangeListRolePermissions(roleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PermissionCatalogEntry>> exchangeListRolePermissions(
            final UUID roleId, final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .addPathSegments("permissions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<PermissionCatalogEntry>>() {});
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param setRolePermissionsRequestBody the request body
     */
    public void updateRolePermissions(
            final UUID roleId, final SetRolePermissionsRequestBody setRolePermissionsRequestBody) {
        updateRolePermissions(roleId, setRolePermissionsRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param setRolePermissionsRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateRolePermissions(
            final UUID roleId,
            final SetRolePermissionsRequestBody setRolePermissionsRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateRolePermissions(roleId, setRolePermissionsRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateRolePermissions(
            final UUID roleId,
            final SetRolePermissionsRequestBody setRolePermissionsRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        Objects.requireNonNull(setRolePermissionsRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .addPathSegments("permissions")
                        .build();
        return client.call("PUT", url)
                .json(setRolePermissionsRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     */
    public void updateRolePermission(final UUID roleId, final UUID permissionId) {
        updateRolePermission(roleId, permissionId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateRolePermission(
            final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
        exchangeUpdateRolePermission(roleId, permissionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateRolePermission(
            final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        Objects.requireNonNull(permissionId, "permission_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .addPathSegments("permissions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "permission_id",
                                        Utils.encodePathParam(
                                                "permission_id", permissionId, "simple", false)))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     */
    public void deleteRolePermission(final UUID roleId, final UUID permissionId) {
        deleteRolePermission(roleId, permissionId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteRolePermission(
            final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
        exchangeDeleteRolePermission(roleId, permissionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteRolePermission(
            final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(roleId, "role_id");
        Objects.requireNonNull(permissionId, "permission_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/roles")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "role_id",
                                        Utils.encodePathParam("role_id", roleId, "simple", false)))
                        .addPathSegments("permissions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "permission_id",
                                        Utils.encodePathParam(
                                                "permission_id", permissionId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param scopePath the {@code scope_path} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessBinding>> listOrganizationAccess(
                final UUID organizationId, final String scopePath) {
            return listOrganizationAccess(
                    organizationId,
                    scopePath,
                    AuthorizationListOrganizationAccessOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param scopePath the {@code scope_path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessBinding>> listOrganizationAccess(
                final UUID organizationId,
                final String scopePath,
                final AuthorizationListOrganizationAccessOptions options) {
            return listOrganizationAccess(
                    organizationId, scopePath, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param scopePath the {@code scope_path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessBinding>> listOrganizationAccess(
                final UUID organizationId,
                final String scopePath,
                final RequestOptions requestOptions) {
            return listOrganizationAccess(
                    organizationId,
                    scopePath,
                    AuthorizationListOrganizationAccessOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param scopePath the {@code scope_path} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessBinding>> listOrganizationAccess(
                final UUID organizationId,
                final String scopePath,
                final AuthorizationListOrganizationAccessOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationAccess(
                            organizationId, scopePath, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/access/check}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param accessCheckRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessCheckResult>> checkAccess(
                final UUID organizationId, final AccessCheckRequestBody accessCheckRequestBody) {
            return checkAccess(organizationId, accessCheckRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/access/check}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param accessCheckRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessCheckResult>> checkAccess(
                final UUID organizationId,
                final AccessCheckRequestBody accessCheckRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCheckAccess(organizationId, accessCheckRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param grantId the {@code grant_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGrant(
                final UUID organizationId, final UUID grantId) {
            return deleteOrganizationGrant(organizationId, grantId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param grantId the {@code grant_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGrant(
                final UUID organizationId,
                final UUID grantId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationGrant(organizationId, grantId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Group>> listOrganizationGroups(final UUID organizationId) {
            return listOrganizationGroups(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Group>> listOrganizationGroups(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationGroups(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createGroupRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Group> createOrganizationGroup(
                final UUID organizationId, final CreateGroupRequestBody createGroupRequestBody) {
            return createOrganizationGroup(
                    organizationId, createGroupRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createGroupRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Group> createOrganizationGroup(
                final UUID organizationId,
                final CreateGroupRequestBody createGroupRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateOrganizationGroup(
                            organizationId, createGroupRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Group> retrieveOrganizationGroup(
                final UUID organizationId, final UUID groupId) {
            return retrieveOrganizationGroup(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Group> retrieveOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeRetrieveOrganizationGroup(organizationId, groupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param updateGroupRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Group> updateOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final UpdateGroupRequestBody updateGroupRequestBody) {
            return updateOrganizationGroup(
                    organizationId, groupId, updateGroupRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param updateGroupRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Group> updateOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final UpdateGroupRequestBody updateGroupRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateOrganizationGroup(
                            organizationId, groupId, updateGroupRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroup(
                final UUID organizationId, final UUID groupId) {
            return deleteOrganizationGroup(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationGroup(organizationId, groupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Grant>> listOrganizationGroupGrants(
                final UUID organizationId, final UUID groupId) {
            return listOrganizationGroupGrants(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Grant>> listOrganizationGroupGrants(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationGroupGrants(organizationId, groupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param createGrantRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Grant> createOrganizationGroupGrant(
                final UUID organizationId,
                final UUID groupId,
                final CreateGrantRequestBody createGrantRequestBody) {
            return createOrganizationGroupGrant(
                    organizationId, groupId, createGrantRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param createGrantRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Grant> createOrganizationGroupGrant(
                final UUID organizationId,
                final UUID groupId,
                final CreateGrantRequestBody createGrantRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateOrganizationGroupGrant(
                            organizationId, groupId, createGrantRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<GroupMember>> listOrganizationGroupMembers(
                final UUID organizationId, final UUID groupId) {
            return listOrganizationGroupMembers(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<GroupMember>> listOrganizationGroupMembers(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationGroupMembers(organizationId, groupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param addGroupMemberRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createOrganizationGroupMember(
                final UUID organizationId,
                final UUID groupId,
                final AddGroupMemberRequestBody addGroupMemberRequestBody) {
            return createOrganizationGroupMember(
                    organizationId, groupId, addGroupMemberRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param addGroupMemberRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createOrganizationGroupMember(
                final UUID organizationId,
                final UUID groupId,
                final AddGroupMemberRequestBody addGroupMemberRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateOrganizationGroupMember(
                            organizationId, groupId, addGroupMemberRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroupMember(
                final UUID organizationId,
                final UUID groupId,
                final String principalType,
                final UUID principalId) {
            return deleteOrganizationGroupMember(
                    organizationId, groupId, principalType, principalId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroupMember(
                final UUID organizationId,
                final UUID groupId,
                final String principalType,
                final UUID principalId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationGroupMember(
                            organizationId, groupId, principalType, principalId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationGroupRole(
                final UUID organizationId, final UUID groupId, final UUID roleId) {
            return updateOrganizationGroupRole(
                    organizationId,
                    groupId,
                    roleId,
                    AuthorizationUpdateOrganizationGroupRoleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final AuthorizationUpdateOrganizationGroupRoleOptions options) {
            return updateOrganizationGroupRole(
                    organizationId, groupId, roleId, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final RequestOptions requestOptions) {
            return updateOrganizationGroupRole(
                    organizationId,
                    groupId,
                    roleId,
                    AuthorizationUpdateOrganizationGroupRoleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final AuthorizationUpdateOrganizationGroupRoleOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateOrganizationGroupRole(
                            organizationId, groupId, roleId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroupRole(
                final UUID organizationId, final UUID groupId, final UUID roleId) {
            return deleteOrganizationGroupRole(
                    organizationId,
                    groupId,
                    roleId,
                    AuthorizationDeleteOrganizationGroupRoleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final AuthorizationDeleteOrganizationGroupRoleOptions options) {
            return deleteOrganizationGroupRole(
                    organizationId, groupId, roleId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final RequestOptions requestOptions) {
            return deleteOrganizationGroupRole(
                    organizationId,
                    groupId,
                    roleId,
                    AuthorizationDeleteOrganizationGroupRoleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final AuthorizationDeleteOrganizationGroupRoleOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationGroupRole(
                            organizationId, groupId, roleId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<OrganizationPolicy>> listOrganizationOrganizationPolicies(
                final UUID organizationId) {
            return listOrganizationOrganizationPolicies(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<OrganizationPolicy>> listOrganizationOrganizationPolicies(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationOrganizationPolicies(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createOrganizationPolicyRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationPolicy> createOrganizationOrganizationPolicy(
                final UUID organizationId,
                final CreateOrganizationPolicyRequestBody createOrganizationPolicyRequestBody) {
            return createOrganizationOrganizationPolicy(
                    organizationId, createOrganizationPolicyRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createOrganizationPolicyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationPolicy> createOrganizationOrganizationPolicy(
                final UUID organizationId,
                final CreateOrganizationPolicyRequestBody createOrganizationPolicyRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateOrganizationOrganizationPolicy(
                            organizationId, createOrganizationPolicyRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param policyId the {@code policy_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationOrganizationPolicy(
                final UUID organizationId, final UUID policyId) {
            return deleteOrganizationOrganizationPolicy(
                    organizationId, policyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param policyId the {@code policy_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationOrganizationPolicy(
                final UUID organizationId,
                final UUID policyId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationOrganizationPolicy(
                            organizationId, policyId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Group>> listOrganizationPrincipalGroups(
                final UUID organizationId, final String principalType, final UUID principalId) {
            return listOrganizationPrincipalGroups(
                    organizationId, principalType, principalId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Group>> listOrganizationPrincipalGroups(
                final UUID organizationId,
                final String principalType,
                final UUID principalId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationPrincipalGroups(
                            organizationId, principalType, principalId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ResolvedGrant>> listOrganizationPrincipalResolvedAccess(
                final UUID organizationId, final String principalType, final UUID principalId) {
            return listOrganizationPrincipalResolvedAccess(
                    organizationId, principalType, principalId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ResolvedGrant>> listOrganizationPrincipalResolvedAccess(
                final UUID organizationId,
                final String principalType,
                final UUID principalId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationPrincipalResolvedAccess(
                            organizationId, principalType, principalId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RoleChangePreview> previewRoleChange(
                final UUID organizationId, final UUID roleId) {
            return previewRoleChange(
                    organizationId,
                    roleId,
                    AuthorizationPreviewRoleChangeOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RoleChangePreview> previewRoleChange(
                final UUID organizationId,
                final UUID roleId,
                final AuthorizationPreviewRoleChangeOptions options) {
            return previewRoleChange(organizationId, roleId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RoleChangePreview> previewRoleChange(
                final UUID organizationId, final UUID roleId, final RequestOptions requestOptions) {
            return previewRoleChange(
                    organizationId,
                    roleId,
                    AuthorizationPreviewRoleChangeOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RoleChangePreview> previewRoleChange(
                final UUID organizationId,
                final UUID roleId,
                final AuthorizationPreviewRoleChangeOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangePreviewRoleChange(organizationId, roleId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Grant>> listOrganizationServiceAccountGrants(
                final UUID organizationId, final UUID serviceAccountId) {
            return listOrganizationServiceAccountGrants(
                    organizationId, serviceAccountId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Grant>> listOrganizationServiceAccountGrants(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationServiceAccountGrants(
                            organizationId, serviceAccountId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param createGrantRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Grant> createOrganizationServiceAccountGrant(
                final UUID organizationId,
                final UUID serviceAccountId,
                final CreateGrantRequestBody createGrantRequestBody) {
            return createOrganizationServiceAccountGrant(
                    organizationId,
                    serviceAccountId,
                    createGrantRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param createGrantRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Grant> createOrganizationServiceAccountGrant(
                final UUID organizationId,
                final UUID serviceAccountId,
                final CreateGrantRequestBody createGrantRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateOrganizationServiceAccountGrant(
                            organizationId,
                            serviceAccountId,
                            createGrantRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationServiceAccountRole(
                final UUID organizationId, final UUID serviceAccountId, final UUID roleId) {
            return updateOrganizationServiceAccountRole(
                    organizationId,
                    serviceAccountId,
                    roleId,
                    AuthorizationUpdateOrganizationServiceAccountRoleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final AuthorizationUpdateOrganizationServiceAccountRoleOptions options) {
            return updateOrganizationServiceAccountRole(
                    organizationId, serviceAccountId, roleId, options, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final RequestOptions requestOptions) {
            return updateOrganizationServiceAccountRole(
                    organizationId,
                    serviceAccountId,
                    roleId,
                    AuthorizationUpdateOrganizationServiceAccountRoleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final AuthorizationUpdateOrganizationServiceAccountRoleOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateOrganizationServiceAccountRole(
                            organizationId, serviceAccountId, roleId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationServiceAccountRole(
                final UUID organizationId, final UUID serviceAccountId, final UUID roleId) {
            return deleteOrganizationServiceAccountRole(
                    organizationId,
                    serviceAccountId,
                    roleId,
                    AuthorizationDeleteOrganizationServiceAccountRoleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final AuthorizationDeleteOrganizationServiceAccountRoleOptions options) {
            return deleteOrganizationServiceAccountRole(
                    organizationId, serviceAccountId, roleId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final RequestOptions requestOptions) {
            return deleteOrganizationServiceAccountRole(
                    organizationId,
                    serviceAccountId,
                    roleId,
                    AuthorizationDeleteOrganizationServiceAccountRoleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final AuthorizationDeleteOrganizationServiceAccountRoleOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationServiceAccountRole(
                            organizationId, serviceAccountId, roleId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Grant>> listOrganizationUserGrants(
                final UUID organizationId, final UUID userId) {
            return listOrganizationUserGrants(organizationId, userId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Grant>> listOrganizationUserGrants(
                final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationUserGrants(organizationId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param createGrantRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Grant> createOrganizationUserGrant(
                final UUID organizationId,
                final UUID userId,
                final CreateGrantRequestBody createGrantRequestBody) {
            return createOrganizationUserGrant(
                    organizationId, userId, createGrantRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param createGrantRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Grant> createOrganizationUserGrant(
                final UUID organizationId,
                final UUID userId,
                final CreateGrantRequestBody createGrantRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateOrganizationUserGrant(
                            organizationId, userId, createGrantRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<MemberRoleBinding>> listOrganizationUserRoleBindings(
                final UUID userId, final UUID organizationId) {
            return listOrganizationUserRoleBindings(userId, organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<MemberRoleBinding>> listOrganizationUserRoleBindings(
                final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationUserRoleBindings(
                            userId, organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Role>> listOrganizationUserRoles(
                final UUID userId, final UUID organizationId) {
            return listOrganizationUserRoles(userId, organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Role>> listOrganizationUserRoles(
                final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListOrganizationUserRoles(userId, organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationUserRole(
                final UUID userId, final UUID roleId, final UUID organizationId) {
            return updateOrganizationUserRole(
                    userId,
                    roleId,
                    organizationId,
                    AuthorizationUpdateOrganizationUserRoleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final AuthorizationUpdateOrganizationUserRoleOptions options) {
            return updateOrganizationUserRole(
                    userId, roleId, organizationId, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final RequestOptions requestOptions) {
            return updateOrganizationUserRole(
                    userId,
                    roleId,
                    organizationId,
                    AuthorizationUpdateOrganizationUserRoleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final AuthorizationUpdateOrganizationUserRoleOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateOrganizationUserRole(
                            userId, roleId, organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUserRole(
                final UUID userId, final UUID roleId, final UUID organizationId) {
            return deleteOrganizationUserRole(
                    userId,
                    roleId,
                    organizationId,
                    AuthorizationDeleteOrganizationUserRoleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final AuthorizationDeleteOrganizationUserRoleOptions options) {
            return deleteOrganizationUserRole(
                    userId, roleId, organizationId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final RequestOptions requestOptions) {
            return deleteOrganizationUserRole(
                    userId,
                    roleId,
                    organizationId,
                    AuthorizationDeleteOrganizationUserRoleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final AuthorizationDeleteOrganizationUserRoleOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteOrganizationUserRole(
                            userId, roleId, organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/permissions}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<PermissionCatalogEntry>> listPermissions() {
            return listPermissions(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/permissions}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PermissionCatalogEntry>> listPermissions(
                final RequestOptions requestOptions) {
            return Authorization.this.exchangeListPermissions(requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/resource-families}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<ResourceFamily>> listResourceFamilies() {
            return listResourceFamilies(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/resource-families}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ResourceFamily>> listResourceFamilies(
                final RequestOptions requestOptions) {
            return Authorization.this.exchangeListResourceFamilies(requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListRolesResponseData> listRoles(final UUID organizationId) {
            return listRoles(
                    organizationId, AuthorizationListRolesOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ListRolesResponseData> listRoles(
                final UUID organizationId, final AuthorizationListRolesOptions options) {
            return listRoles(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListRolesResponseData> listRoles(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listRoles(organizationId, AuthorizationListRolesOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListRolesResponseData> listRoles(
                final UUID organizationId,
                final AuthorizationListRolesOptions options,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeListRoles(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/roles}.
         *
         * @param createRoleRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Role> createRole(final CreateRoleRequestBody createRoleRequestBody) {
            return createRole(createRoleRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/roles}.
         *
         * @param createRoleRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Role> createRole(
                final CreateRoleRequestBody createRoleRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeCreateRole(createRoleRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Role> retrieveRole(final UUID roleId) {
            return retrieveRole(roleId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Role> retrieveRole(
                final UUID roleId, final RequestOptions requestOptions) {
            return Authorization.this.exchangeRetrieveRole(roleId, requestOptions).sendRaw();
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param updateRoleRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Role> updateRole(
                final UUID roleId, final UpdateRoleRequestBody updateRoleRequestBody) {
            return updateRole(roleId, updateRoleRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param updateRoleRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Role> updateRole(
                final UUID roleId,
                final UpdateRoleRequestBody updateRoleRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateRole(roleId, updateRoleRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteRole(final UUID roleId) {
            return deleteRole(roleId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteRole(
                final UUID roleId, final RequestOptions requestOptions) {
            return Authorization.this.exchangeDeleteRole(roleId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PermissionCatalogEntry>> listRolePermissions(final UUID roleId) {
            return listRolePermissions(roleId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PermissionCatalogEntry>> listRolePermissions(
                final UUID roleId, final RequestOptions requestOptions) {
            return Authorization.this.exchangeListRolePermissions(roleId, requestOptions).sendRaw();
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param setRolePermissionsRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateRolePermissions(
                final UUID roleId,
                final SetRolePermissionsRequestBody setRolePermissionsRequestBody) {
            return updateRolePermissions(
                    roleId, setRolePermissionsRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param setRolePermissionsRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateRolePermissions(
                final UUID roleId,
                final SetRolePermissionsRequestBody setRolePermissionsRequestBody,
                final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateRolePermissions(
                            roleId, setRolePermissionsRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateRolePermission(final UUID roleId, final UUID permissionId) {
            return updateRolePermission(roleId, permissionId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateRolePermission(
                final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeUpdateRolePermission(roleId, permissionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteRolePermission(final UUID roleId, final UUID permissionId) {
            return deleteRolePermission(roleId, permissionId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteRolePermission(
                final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
            return Authorization.this
                    .exchangeDeleteRolePermission(roleId, permissionId, requestOptions)
                    .sendRaw();
        }
    }
}
