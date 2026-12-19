// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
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

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code authorization} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AuthorizationAsync {
    private final Authorization sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AuthorizationAsync(Authorization sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessBinding>> listOrganizationAccess(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessBinding>> listOrganizationAccess(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessBinding>> listOrganizationAccess(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessBinding>> listOrganizationAccess(
            final UUID organizationId,
            final String scopePath,
            final AuthorizationListOrganizationAccessOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAccess(
                        organizationId, scopePath, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/access/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param accessCheckRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessCheckResult>> checkAccess(
            final UUID organizationId, final AccessCheckRequestBody accessCheckRequestBody) {
        return checkAccess(organizationId, accessCheckRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/access/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param accessCheckRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessCheckResult>> checkAccess(
            final UUID organizationId,
            final AccessCheckRequestBody accessCheckRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCheckAccess(organizationId, accessCheckRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param grantId the {@code grant_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGrant(
            final UUID organizationId, final UUID grantId) {
        return deleteOrganizationGrant(organizationId, grantId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param grantId the {@code grant_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGrant(
            final UUID organizationId, final UUID grantId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationGrant(organizationId, grantId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Group>> listOrganizationGroups(final UUID organizationId) {
        return listOrganizationGroups(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Group>> listOrganizationGroups(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationGroups(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createGroupRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Group> createOrganizationGroup(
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
     * @return the response body, once received
     */
    public CompletableFuture<Group> createOrganizationGroup(
            final UUID organizationId,
            final CreateGroupRequestBody createGroupRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationGroup(
                        organizationId, createGroupRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Group> retrieveOrganizationGroup(
            final UUID organizationId, final UUID groupId) {
        return retrieveOrganizationGroup(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Group> retrieveOrganizationGroup(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationGroup(organizationId, groupId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param updateGroupRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Group> updateOrganizationGroup(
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
     * @return the response body, once received
     */
    public CompletableFuture<Group> updateOrganizationGroup(
            final UUID organizationId,
            final UUID groupId,
            final UpdateGroupRequestBody updateGroupRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationGroup(
                        organizationId, groupId, updateGroupRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroup(
            final UUID organizationId, final UUID groupId) {
        return deleteOrganizationGroup(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroup(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationGroup(organizationId, groupId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Grant>> listOrganizationGroupGrants(
            final UUID organizationId, final UUID groupId) {
        return listOrganizationGroupGrants(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Grant>> listOrganizationGroupGrants(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationGroupGrants(organizationId, groupId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param createGrantRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Grant> createOrganizationGroupGrant(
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
     * @return the response body, once received
     */
    public CompletableFuture<Grant> createOrganizationGroupGrant(
            final UUID organizationId,
            final UUID groupId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationGroupGrant(
                        organizationId, groupId, createGrantRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<GroupMember>> listOrganizationGroupMembers(
            final UUID organizationId, final UUID groupId) {
        return listOrganizationGroupMembers(organizationId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<GroupMember>> listOrganizationGroupMembers(
            final UUID organizationId, final UUID groupId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationGroupMembers(organizationId, groupId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param addGroupMemberRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createOrganizationGroupMember(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> createOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final AddGroupMemberRequestBody addGroupMemberRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationGroupMember(
                        organizationId, groupId, addGroupMemberRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroupMember(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroupMember(
            final UUID organizationId,
            final UUID groupId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationGroupMember(
                        organizationId, groupId, principalType, principalId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationGroupRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationGroupRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationGroupRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationGroupRoleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationGroupRole(
                        organizationId, groupId, roleId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroupRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroupRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroupRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationGroupRole(
            final UUID organizationId,
            final UUID groupId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationGroupRoleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationGroupRole(
                        organizationId, groupId, roleId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<OrganizationPolicy>> listOrganizationOrganizationPolicies(
            final UUID organizationId) {
        return listOrganizationOrganizationPolicies(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<OrganizationPolicy>> listOrganizationOrganizationPolicies(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationOrganizationPolicies(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createOrganizationPolicyRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationPolicy> createOrganizationOrganizationPolicy(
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
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationPolicy> createOrganizationOrganizationPolicy(
            final UUID organizationId,
            final CreateOrganizationPolicyRequestBody createOrganizationPolicyRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationOrganizationPolicy(
                        organizationId, createOrganizationPolicyRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param policyId the {@code policy_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationOrganizationPolicy(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationOrganizationPolicy(
            final UUID organizationId, final UUID policyId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationOrganizationPolicy(
                        organizationId, policyId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Group>> listOrganizationPrincipalGroups(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<Group>> listOrganizationPrincipalGroups(
            final UUID organizationId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationPrincipalGroups(
                        organizationId, principalType, principalId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param principalType the {@code principal_type} path parameter
     * @param principalId the {@code principal_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ResolvedGrant>> listOrganizationPrincipalResolvedAccess(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<ResolvedGrant>> listOrganizationPrincipalResolvedAccess(
            final UUID organizationId,
            final String principalType,
            final UUID principalId,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationPrincipalResolvedAccess(
                        organizationId, principalType, principalId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RoleChangePreview> previewRoleChange(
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
     * @return the response body, once received
     */
    public CompletableFuture<RoleChangePreview> previewRoleChange(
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
     * @return the response body, once received
     */
    public CompletableFuture<RoleChangePreview> previewRoleChange(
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
     * @return the response body, once received
     */
    public CompletableFuture<RoleChangePreview> previewRoleChange(
            final UUID organizationId,
            final UUID roleId,
            final AuthorizationPreviewRoleChangeOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewRoleChange(organizationId, roleId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Grant>> listOrganizationServiceAccountGrants(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<Grant>> listOrganizationServiceAccountGrants(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationServiceAccountGrants(
                        organizationId, serviceAccountId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param createGrantRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Grant> createOrganizationServiceAccountGrant(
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
     * @return the response body, once received
     */
    public CompletableFuture<Grant> createOrganizationServiceAccountGrant(
            final UUID organizationId,
            final UUID serviceAccountId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationServiceAccountGrant(
                        organizationId, serviceAccountId, createGrantRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationServiceAccountRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationServiceAccountRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationServiceAccountRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationUpdateOrganizationServiceAccountRoleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationServiceAccountRole(
                        organizationId, serviceAccountId, roleId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationServiceAccountRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationServiceAccountRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationServiceAccountRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationServiceAccountRole(
            final UUID organizationId,
            final UUID serviceAccountId,
            final UUID roleId,
            final AuthorizationDeleteOrganizationServiceAccountRoleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationServiceAccountRole(
                        organizationId, serviceAccountId, roleId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Grant>> listOrganizationUserGrants(
            final UUID organizationId, final UUID userId) {
        return listOrganizationUserGrants(organizationId, userId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Grant>> listOrganizationUserGrants(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationUserGrants(organizationId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param createGrantRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Grant> createOrganizationUserGrant(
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
     * @return the response body, once received
     */
    public CompletableFuture<Grant> createOrganizationUserGrant(
            final UUID organizationId,
            final UUID userId,
            final CreateGrantRequestBody createGrantRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationUserGrant(
                        organizationId, userId, createGrantRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<MemberRoleBinding>> listOrganizationUserRoleBindings(
            final UUID userId, final UUID organizationId) {
        return listOrganizationUserRoleBindings(userId, organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<MemberRoleBinding>> listOrganizationUserRoleBindings(
            final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationUserRoleBindings(userId, organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Role>> listOrganizationUserRoles(
            final UUID userId, final UUID organizationId) {
        return listOrganizationUserRoles(userId, organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
     *
     * @param userId the {@code user_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Role>> listOrganizationUserRoles(
            final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationUserRoles(userId, organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationUserRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationUserRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationUserRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationUpdateOrganizationUserRoleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationUserRole(
                        userId, roleId, organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
     *
     * @param userId the {@code user_id} path parameter
     * @param roleId the {@code role_id} path parameter
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUserRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUserRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUserRole(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUserRole(
            final UUID userId,
            final UUID roleId,
            final UUID organizationId,
            final AuthorizationDeleteOrganizationUserRoleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationUserRole(
                        userId, roleId, organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/permissions}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<PermissionCatalogEntry>> listPermissions() {
        return listPermissions(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/permissions}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PermissionCatalogEntry>> listPermissions(
            final RequestOptions requestOptions) {
        return sync.exchangeListPermissions(requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/resource-families}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<ResourceFamily>> listResourceFamilies() {
        return listResourceFamilies(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/resource-families}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ResourceFamily>> listResourceFamilies(
            final RequestOptions requestOptions) {
        return sync.exchangeListResourceFamilies(requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListRolesResponseData> listRoles(final UUID organizationId) {
        return listRoles(
                organizationId, AuthorizationListRolesOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ListRolesResponseData> listRoles(
            final UUID organizationId, final AuthorizationListRolesOptions options) {
        return listRoles(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListRolesResponseData> listRoles(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listRoles(organizationId, AuthorizationListRolesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/roles}.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListRolesResponseData> listRoles(
            final UUID organizationId,
            final AuthorizationListRolesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRoles(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/roles}.
     *
     * @param createRoleRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Role> createRole(final CreateRoleRequestBody createRoleRequestBody) {
        return createRole(createRoleRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/roles}.
     *
     * @param createRoleRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Role> createRole(
            final CreateRoleRequestBody createRoleRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateRole(createRoleRequestBody, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Role> retrieveRole(final UUID roleId) {
        return retrieveRole(roleId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Role> retrieveRole(
            final UUID roleId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveRole(roleId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param updateRoleRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Role> updateRole(
            final UUID roleId, final UpdateRoleRequestBody updateRoleRequestBody) {
        return updateRole(roleId, updateRoleRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param updateRoleRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Role> updateRole(
            final UUID roleId,
            final UpdateRoleRequestBody updateRoleRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRole(roleId, updateRoleRequestBody, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteRole(final UUID roleId) {
        return deleteRole(roleId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteRole(
            final UUID roleId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteRole(roleId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PermissionCatalogEntry>> listRolePermissions(final UUID roleId) {
        return listRolePermissions(roleId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PermissionCatalogEntry>> listRolePermissions(
            final UUID roleId, final RequestOptions requestOptions) {
        return sync.exchangeListRolePermissions(roleId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param setRolePermissionsRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateRolePermissions(
            final UUID roleId, final SetRolePermissionsRequestBody setRolePermissionsRequestBody) {
        return updateRolePermissions(roleId, setRolePermissionsRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/roles/{role_id}/permissions}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param setRolePermissionsRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateRolePermissions(
            final UUID roleId,
            final SetRolePermissionsRequestBody setRolePermissionsRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRolePermissions(
                        roleId, setRolePermissionsRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateRolePermission(
            final UUID roleId, final UUID permissionId) {
        return updateRolePermission(roleId, permissionId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateRolePermission(
            final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
        return sync.exchangeUpdateRolePermission(roleId, permissionId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteRolePermission(
            final UUID roleId, final UUID permissionId) {
        return deleteRolePermission(roleId, permissionId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
     *
     * @param roleId the {@code role_id} path parameter
     * @param permissionId the {@code permission_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteRolePermission(
            final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteRolePermission(roleId, permissionId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param scopePath the {@code scope_path} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessBinding>>> listOrganizationAccess(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessBinding>>> listOrganizationAccess(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessBinding>>> listOrganizationAccess(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessBinding>>> listOrganizationAccess(
                final UUID organizationId,
                final String scopePath,
                final AuthorizationListOrganizationAccessOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAccess(
                            organizationId, scopePath, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/access/check}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param accessCheckRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessCheckResult>>> checkAccess(
                final UUID organizationId, final AccessCheckRequestBody accessCheckRequestBody) {
            return checkAccess(organizationId, accessCheckRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/access/check}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param accessCheckRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessCheckResult>>> checkAccess(
                final UUID organizationId,
                final AccessCheckRequestBody accessCheckRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCheckAccess(organizationId, accessCheckRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param grantId the {@code grant_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGrant(
                final UUID organizationId, final UUID grantId) {
            return deleteOrganizationGrant(organizationId, grantId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param grantId the {@code grant_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGrant(
                final UUID organizationId,
                final UUID grantId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationGrant(organizationId, grantId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Group>>> listOrganizationGroups(
                final UUID organizationId) {
            return listOrganizationGroups(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Group>>> listOrganizationGroups(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationGroups(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createGroupRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Group>> createOrganizationGroup(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Group>> createOrganizationGroup(
                final UUID organizationId,
                final CreateGroupRequestBody createGroupRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationGroup(
                            organizationId, createGroupRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Group>> retrieveOrganizationGroup(
                final UUID organizationId, final UUID groupId) {
            return retrieveOrganizationGroup(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Group>> retrieveOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationGroup(organizationId, groupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param updateGroupRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Group>> updateOrganizationGroup(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Group>> updateOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final UpdateGroupRequestBody updateGroupRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationGroup(
                            organizationId, groupId, updateGroupRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroup(
                final UUID organizationId, final UUID groupId) {
            return deleteOrganizationGroup(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroup(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationGroup(organizationId, groupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Grant>>> listOrganizationGroupGrants(
                final UUID organizationId, final UUID groupId) {
            return listOrganizationGroupGrants(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Grant>>> listOrganizationGroupGrants(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationGroupGrants(organizationId, groupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param createGrantRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Grant>> createOrganizationGroupGrant(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Grant>> createOrganizationGroupGrant(
                final UUID organizationId,
                final UUID groupId,
                final CreateGrantRequestBody createGrantRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationGroupGrant(
                            organizationId, groupId, createGrantRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GroupMember>>> listOrganizationGroupMembers(
                final UUID organizationId, final UUID groupId) {
            return listOrganizationGroupMembers(organizationId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GroupMember>>> listOrganizationGroupMembers(
                final UUID organizationId,
                final UUID groupId,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationGroupMembers(
                            organizationId, groupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param addGroupMemberRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createOrganizationGroupMember(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createOrganizationGroupMember(
                final UUID organizationId,
                final UUID groupId,
                final AddGroupMemberRequestBody addGroupMemberRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationGroupMember(
                            organizationId, groupId, addGroupMemberRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroupMember(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroupMember(
                final UUID organizationId,
                final UUID groupId,
                final String principalType,
                final UUID principalId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationGroupMember(
                            organizationId, groupId, principalType, principalId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationGroupRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationGroupRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationGroupRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final AuthorizationUpdateOrganizationGroupRoleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationGroupRole(
                            organizationId, groupId, roleId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroupRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroupRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroupRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationGroupRole(
                final UUID organizationId,
                final UUID groupId,
                final UUID roleId,
                final AuthorizationDeleteOrganizationGroupRoleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationGroupRole(
                            organizationId, groupId, roleId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<OrganizationPolicy>>>
                listOrganizationOrganizationPolicies(final UUID organizationId) {
            return listOrganizationOrganizationPolicies(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<OrganizationPolicy>>>
                listOrganizationOrganizationPolicies(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationOrganizationPolicies(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createOrganizationPolicyRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationPolicy>>
                createOrganizationOrganizationPolicy(
                        final UUID organizationId,
                        final CreateOrganizationPolicyRequestBody
                                createOrganizationPolicyRequestBody) {
            return createOrganizationOrganizationPolicy(
                    organizationId, createOrganizationPolicyRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/organization-policies}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createOrganizationPolicyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationPolicy>>
                createOrganizationOrganizationPolicy(
                        final UUID organizationId,
                        final CreateOrganizationPolicyRequestBody
                                createOrganizationPolicyRequestBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationOrganizationPolicy(
                            organizationId, createOrganizationPolicyRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param policyId the {@code policy_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationOrganizationPolicy(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationOrganizationPolicy(
                final UUID organizationId,
                final UUID policyId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationOrganizationPolicy(
                            organizationId, policyId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Group>>> listOrganizationPrincipalGroups(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Group>>> listOrganizationPrincipalGroups(
                final UUID organizationId,
                final String principalType,
                final UUID principalId,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationPrincipalGroups(
                            organizationId, principalType, principalId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param principalType the {@code principal_type} path parameter
         * @param principalId the {@code principal_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ResolvedGrant>>>
                listOrganizationPrincipalResolvedAccess(
                        final UUID organizationId,
                        final String principalType,
                        final UUID principalId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ResolvedGrant>>>
                listOrganizationPrincipalResolvedAccess(
                        final UUID organizationId,
                        final String principalType,
                        final UUID principalId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationPrincipalResolvedAccess(
                            organizationId, principalType, principalId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RoleChangePreview>> previewRoleChange(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RoleChangePreview>> previewRoleChange(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RoleChangePreview>> previewRoleChange(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RoleChangePreview>> previewRoleChange(
                final UUID organizationId,
                final UUID roleId,
                final AuthorizationPreviewRoleChangeOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewRoleChange(organizationId, roleId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Grant>>> listOrganizationServiceAccountGrants(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Grant>>> listOrganizationServiceAccountGrants(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationServiceAccountGrants(
                            organizationId, serviceAccountId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param createGrantRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Grant>> createOrganizationServiceAccountGrant(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Grant>> createOrganizationServiceAccountGrant(
                final UUID organizationId,
                final UUID serviceAccountId,
                final CreateGrantRequestBody createGrantRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationServiceAccountGrant(
                            organizationId,
                            serviceAccountId,
                            createGrantRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationServiceAccountRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationServiceAccountRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationServiceAccountRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final AuthorizationUpdateOrganizationServiceAccountRoleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationServiceAccountRole(
                            organizationId, serviceAccountId, roleId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationServiceAccountRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationServiceAccountRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationServiceAccountRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationServiceAccountRole(
                final UUID organizationId,
                final UUID serviceAccountId,
                final UUID roleId,
                final AuthorizationDeleteOrganizationServiceAccountRoleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationServiceAccountRole(
                            organizationId, serviceAccountId, roleId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Grant>>> listOrganizationUserGrants(
                final UUID organizationId, final UUID userId) {
            return listOrganizationUserGrants(organizationId, userId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Grant>>> listOrganizationUserGrants(
                final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationUserGrants(organizationId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/grants}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param createGrantRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Grant>> createOrganizationUserGrant(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Grant>> createOrganizationUserGrant(
                final UUID organizationId,
                final UUID userId,
                final CreateGrantRequestBody createGrantRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationUserGrant(
                            organizationId, userId, createGrantRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MemberRoleBinding>>>
                listOrganizationUserRoleBindings(final UUID userId, final UUID organizationId) {
            return listOrganizationUserRoleBindings(userId, organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MemberRoleBinding>>>
                listOrganizationUserRoleBindings(
                        final UUID userId,
                        final UUID organizationId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationUserRoleBindings(
                            userId, organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Role>>> listOrganizationUserRoles(
                final UUID userId, final UUID organizationId) {
            return listOrganizationUserRoles(userId, organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users/{user_id}/roles}.
         *
         * @param userId the {@code user_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Role>>> listOrganizationUserRoles(
                final UUID userId, final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationUserRoles(userId, organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationUserRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationUserRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationUserRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final AuthorizationUpdateOrganizationUserRoleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationUserRole(
                            userId, roleId, organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}}.
         *
         * @param userId the {@code user_id} path parameter
         * @param roleId the {@code role_id} path parameter
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUserRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUserRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUserRole(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUserRole(
                final UUID userId,
                final UUID roleId,
                final UUID organizationId,
                final AuthorizationDeleteOrganizationUserRoleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationUserRole(
                            userId, roleId, organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/permissions}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PermissionCatalogEntry>>> listPermissions() {
            return listPermissions(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/permissions}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PermissionCatalogEntry>>> listPermissions(
                final RequestOptions requestOptions) {
            return sync.exchangeListPermissions(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/resource-families}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ResourceFamily>>> listResourceFamilies() {
            return listResourceFamilies(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/resource-families}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ResourceFamily>>> listResourceFamilies(
                final RequestOptions requestOptions) {
            return sync.exchangeListResourceFamilies(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRolesResponseData>> listRoles(
                final UUID organizationId) {
            return listRoles(
                    organizationId, AuthorizationListRolesOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRolesResponseData>> listRoles(
                final UUID organizationId, final AuthorizationListRolesOptions options) {
            return listRoles(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRolesResponseData>> listRoles(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listRoles(organizationId, AuthorizationListRolesOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/roles}.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRolesResponseData>> listRoles(
                final UUID organizationId,
                final AuthorizationListRolesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListRoles(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/roles}.
         *
         * @param createRoleRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Role>> createRole(
                final CreateRoleRequestBody createRoleRequestBody) {
            return createRole(createRoleRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/roles}.
         *
         * @param createRoleRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Role>> createRole(
                final CreateRoleRequestBody createRoleRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateRole(createRoleRequestBody, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Role>> retrieveRole(final UUID roleId) {
            return retrieveRole(roleId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Role>> retrieveRole(
                final UUID roleId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveRole(roleId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param updateRoleRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Role>> updateRole(
                final UUID roleId, final UpdateRoleRequestBody updateRoleRequestBody) {
            return updateRole(roleId, updateRoleRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param updateRoleRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Role>> updateRole(
                final UUID roleId,
                final UpdateRoleRequestBody updateRoleRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRole(roleId, updateRoleRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteRole(final UUID roleId) {
            return deleteRole(roleId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteRole(
                final UUID roleId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteRole(roleId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PermissionCatalogEntry>>> listRolePermissions(
                final UUID roleId) {
            return listRolePermissions(roleId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PermissionCatalogEntry>>> listRolePermissions(
                final UUID roleId, final RequestOptions requestOptions) {
            return sync.exchangeListRolePermissions(roleId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/roles/{role_id}/permissions}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param setRolePermissionsRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateRolePermissions(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateRolePermissions(
                final UUID roleId,
                final SetRolePermissionsRequestBody setRolePermissionsRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRolePermissions(
                            roleId, setRolePermissionsRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateRolePermission(
                final UUID roleId, final UUID permissionId) {
            return updateRolePermission(roleId, permissionId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateRolePermission(
                final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
            return sync.exchangeUpdateRolePermission(roleId, permissionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteRolePermission(
                final UUID roleId, final UUID permissionId) {
            return deleteRolePermission(roleId, permissionId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/roles/{role_id}/permissions/{permission_id}}.
         *
         * @param roleId the {@code role_id} path parameter
         * @param permissionId the {@code permission_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteRolePermission(
                final UUID roleId, final UUID permissionId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteRolePermission(roleId, permissionId, requestOptions)
                    .sendRawAsync();
        }
    }
}
