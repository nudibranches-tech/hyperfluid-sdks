// this file is @generated

import { type AccessBinding, AccessBindingSerializer } from "../models/accessBinding.js";
import {
  type AccessCheckRequestBody,
  AccessCheckRequestBodySerializer,
} from "../models/accessCheckRequestBody.js";
import {
  type AccessCheckResult,
  AccessCheckResultSerializer,
} from "../models/accessCheckResult.js";
import {
  type AddGroupMemberRequestBody,
  AddGroupMemberRequestBodySerializer,
} from "../models/addGroupMemberRequestBody.js";
import {
  type CreateGrantRequestBody,
  CreateGrantRequestBodySerializer,
} from "../models/createGrantRequestBody.js";
import {
  type CreateGroupRequestBody,
  CreateGroupRequestBodySerializer,
} from "../models/createGroupRequestBody.js";
import {
  type CreateOrganizationPolicyRequestBody,
  CreateOrganizationPolicyRequestBodySerializer,
} from "../models/createOrganizationPolicyRequestBody.js";
import {
  type CreateRoleRequestBody,
  CreateRoleRequestBodySerializer,
} from "../models/createRoleRequestBody.js";
import { type Grant, GrantSerializer } from "../models/grant.js";
import { type Group, GroupSerializer } from "../models/group.js";
import { type GroupMember, GroupMemberSerializer } from "../models/groupMember.js";
import {
  type ListRolesResponseData,
  ListRolesResponseDataSerializer,
} from "../models/listRolesResponseData.js";
import {
  type MemberRoleBinding,
  MemberRoleBindingSerializer,
} from "../models/memberRoleBinding.js";
import {
  type OrganizationPolicy,
  OrganizationPolicySerializer,
} from "../models/organizationPolicy.js";
import {
  type PermissionCatalogEntry,
  PermissionCatalogEntrySerializer,
} from "../models/permissionCatalogEntry.js";
import { type ResolvedGrant, ResolvedGrantSerializer } from "../models/resolvedGrant.js";
import {
  type ResourceFamily,
  ResourceFamilySerializer,
} from "../models/resourceFamily.js";
import { type Role, RoleSerializer } from "../models/role.js";
import {
  type RoleChangePreview,
  RoleChangePreviewSerializer,
} from "../models/roleChangePreview.js";
import {
  type SetRolePermissionsRequestBody,
  SetRolePermissionsRequestBodySerializer,
} from "../models/setRolePermissionsRequestBody.js";
import {
  type UpdateGroupRequestBody,
  UpdateGroupRequestBodySerializer,
} from "../models/updateGroupRequestBody.js";
import {
  type UpdateRoleRequestBody,
  UpdateRoleRequestBodySerializer,
} from "../models/updateRoleRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOrganizationAccess`. */
export interface AuthorizationListOrganizationAccessOptions {
  /** The resource's path in the org tree (e.g. a harbor slug `team-a`). */
  scopePath: string;
  /**
   * When `true`, also return the bindings that reach this resource through
   * inheritance (org-wide, ancestor folders, covering wildcards), each flagged
   * `inherited` — the GCP/Azure "inherited from a parent" rows. Defaults to
   * `false`, returning only the bindings attached to exactly this path.
   */
  includeInherited?: boolean | undefined;
  /**
   * When `true`, also return the bindings attached beneath this path
   * (`scope_path/...`, wildcard patterns included). Defaults to `false`.
   */
  includeDescendants?: boolean | undefined;
}

/** The query and header parameters of `updateOrganizationGroupRole`. */
export interface AuthorizationUpdateOrganizationGroupRoleOptions {
  scopePath?: string | undefined;
  resourceUuid?: string | undefined;
  /**
   * Resource family of the bound resource (e.g. `secret`). Filters the role
   * bundle to that family so a scoped role grant applies only its same-family
   * permissions. Only valid with an exact `scope_path`.
   */
  resourceType?: string | undefined;
}

/** The query and header parameters of `deleteOrganizationGroupRole`. */
export interface AuthorizationDeleteOrganizationGroupRoleOptions {
  scopePath?: string | undefined;
  resourceUuid?: string | undefined;
  /**
   * Resource family of the bound resource (e.g. `secret`). Filters the role
   * bundle to that family so a scoped role grant applies only its same-family
   * permissions. Only valid with an exact `scope_path`.
   */
  resourceType?: string | undefined;
}

/** The query and header parameters of `previewRoleChange`. */
export interface AuthorizationPreviewRoleChangeOptions {
  /** Permission ids the edit adds, separated by commas. */
  add?: string | undefined;
  /** Permission ids the edit removes, separated by commas. */
  remove?: string | undefined;
}

/** The query and header parameters of `updateOrganizationServiceAccountRole`. */
export interface AuthorizationUpdateOrganizationServiceAccountRoleOptions {
  scopePath?: string | undefined;
  resourceUuid?: string | undefined;
  /**
   * Resource family of the bound resource (e.g. `secret`). Filters the role
   * bundle to that family so a scoped role grant applies only its same-family
   * permissions. Only valid with an exact `scope_path`.
   */
  resourceType?: string | undefined;
}

/** The query and header parameters of `deleteOrganizationServiceAccountRole`. */
export interface AuthorizationDeleteOrganizationServiceAccountRoleOptions {
  scopePath?: string | undefined;
  resourceUuid?: string | undefined;
  /**
   * Resource family of the bound resource (e.g. `secret`). Filters the role
   * bundle to that family so a scoped role grant applies only its same-family
   * permissions. Only valid with an exact `scope_path`.
   */
  resourceType?: string | undefined;
}

/** The query and header parameters of `updateOrganizationUserRole`. */
export interface AuthorizationUpdateOrganizationUserRoleOptions {
  scopePath?: string | undefined;
  resourceUuid?: string | undefined;
  /**
   * Resource family of the bound resource (e.g. `secret`). Filters the role
   * bundle to that family so a scoped role grant ("Editor on this secret")
   * applies only its same-family permissions. Only valid with an exact
   * `scope_path`.
   */
  resourceType?: string | undefined;
}

/** The query and header parameters of `deleteOrganizationUserRole`. */
export interface AuthorizationDeleteOrganizationUserRoleOptions {
  scopePath?: string | undefined;
}

/** The query and header parameters of `listRoles`. */
export interface AuthorizationListRolesOptions {
  /** Case-insensitive substring filter on the role name. */
  name?: string | undefined;
  organizationId: string;
}

/**
 * The authorization operations, reached through the client's `authorization`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Authorization {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/access`. */
  public listOrganizationAccess(
    organizationId: string,
    options: AuthorizationListOrganizationAccessOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AccessBinding[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("scope_path", options.scopePath);
    request.setQueryParam("include_inherited", options?.includeInherited);
    request.setQueryParam("include_descendants", options?.includeDescendants);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AccessBindingSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/access/check`. */
  public checkAccess(
    organizationId: string,
    accessCheckRequestBody: AccessCheckRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessCheckResult[]> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/access/check"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AccessCheckRequestBodySerializer.serialize(accessCheckRequestBody));
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AccessCheckResultSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}`. */
  public deleteOrganizationGrant(
    organizationId: string,
    grantId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/grants/{grant_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("grant_id", grantId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/groups`. */
  public listOrganizationGroups(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Group[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/groups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GroupSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/groups`. */
  public createOrganizationGroup(
    organizationId: string,
    createGroupRequestBody: CreateGroupRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Group> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/groups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateGroupRequestBodySerializer.serialize(createGroupRequestBody));
    return request.send(this.requestCtx, GroupSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/groups/{group_id}`. */
  public retrieveOrganizationGroup(
    organizationId: string,
    groupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Group> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/groups/{group_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    return request.send(this.requestCtx, GroupSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/groups/{group_id}`. */
  public updateOrganizationGroup(
    organizationId: string,
    groupId: string,
    updateGroupRequestBody: UpdateGroupRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Group> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/groups/{group_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    request.setBody(UpdateGroupRequestBodySerializer.serialize(updateGroupRequestBody));
    return request.send(this.requestCtx, GroupSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/groups/{group_id}`. */
  public deleteOrganizationGroup(
    organizationId: string,
    groupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/groups/{group_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants`. */
  public listOrganizationGroupGrants(
    organizationId: string,
    groupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Grant[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/grants"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GrantSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants`. */
  public createOrganizationGroupGrant(
    organizationId: string,
    groupId: string,
    createGrantRequestBody: CreateGrantRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Grant> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/grants"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    request.setBody(CreateGrantRequestBodySerializer.serialize(createGrantRequestBody));
    return request.send(this.requestCtx, GrantSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/groups/{group_id}/members`. */
  public listOrganizationGroupMembers(
    organizationId: string,
    groupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GroupMember[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/members"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GroupMemberSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/groups/{group_id}/members`. */
  public createOrganizationGroupMember(
    organizationId: string,
    groupId: string,
    addGroupMemberRequestBody: AddGroupMemberRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/members"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    request.setBody(
      AddGroupMemberRequestBodySerializer.serialize(addGroupMemberRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}`. */
  public deleteOrganizationGroupMember(
    organizationId: string,
    groupId: string,
    principalType: string,
    principalId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    request.setPathParam("principal_type", principalType);
    request.setStyledPathParam("principal_id", principalId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`. */
  public updateOrganizationGroupRole(
    organizationId: string,
    groupId: string,
    roleId: string,
    options?: AuthorizationUpdateOrganizationGroupRoleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setQueryParam("scope_path", options?.scopePath);
    request.setQueryParam("resource_uuid", options?.resourceUuid);
    request.setQueryParam("resource_type", options?.resourceType);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`. */
  public deleteOrganizationGroupRole(
    organizationId: string,
    groupId: string,
    roleId: string,
    options?: AuthorizationDeleteOrganizationGroupRoleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("group_id", groupId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setQueryParam("scope_path", options?.scopePath);
    request.setQueryParam("resource_uuid", options?.resourceUuid);
    request.setQueryParam("resource_type", options?.resourceType);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/organization-policies`. */
  public listOrganizationOrganizationPolicies(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationPolicy[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/organization-policies"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          OrganizationPolicySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/organization-policies`. */
  public createOrganizationOrganizationPolicy(
    organizationId: string,
    createOrganizationPolicyRequestBody: CreateOrganizationPolicyRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationPolicy> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/organization-policies"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateOrganizationPolicyRequestBodySerializer.serialize(
        createOrganizationPolicyRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      OrganizationPolicySerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}`. */
  public deleteOrganizationOrganizationPolicy(
    organizationId: string,
    policyId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/organization-policies/{policy_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("policy_id", policyId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups`. */
  public listOrganizationPrincipalGroups(
    organizationId: string,
    principalType: string,
    principalId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Group[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("principal_type", principalType);
    request.setStyledPathParam("principal_id", principalId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GroupSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access`. */
  public listOrganizationPrincipalResolvedAccess(
    organizationId: string,
    principalType: string,
    principalId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ResolvedGrant[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("principal_type", principalType);
    request.setStyledPathParam("principal_id", principalId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ResolvedGrantSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview`. */
  public previewRoleChange(
    organizationId: string,
    roleId: string,
    options?: AuthorizationPreviewRoleChangeOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RoleChangePreview> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/roles/{role_id}/change-preview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setQueryParam("add", options?.add);
    request.setQueryParam("remove", options?.remove);
    return request.send(
      this.requestCtx,
      RoleChangePreviewSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`. */
  public listOrganizationServiceAccountGrants(
    organizationId: string,
    serviceAccountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Grant[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GrantSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`. */
  public createOrganizationServiceAccountGrant(
    organizationId: string,
    serviceAccountId: string,
    createGrantRequestBody: CreateGrantRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Grant> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    request.setBody(CreateGrantRequestBodySerializer.serialize(createGrantRequestBody));
    return request.send(this.requestCtx, GrantSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`. */
  public updateOrganizationServiceAccountRole(
    organizationId: string,
    serviceAccountId: string,
    roleId: string,
    options?: AuthorizationUpdateOrganizationServiceAccountRoleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setQueryParam("scope_path", options?.scopePath);
    request.setQueryParam("resource_uuid", options?.resourceUuid);
    request.setQueryParam("resource_type", options?.resourceType);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`. */
  public deleteOrganizationServiceAccountRole(
    organizationId: string,
    serviceAccountId: string,
    roleId: string,
    options?: AuthorizationDeleteOrganizationServiceAccountRoleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setQueryParam("scope_path", options?.scopePath);
    request.setQueryParam("resource_uuid", options?.resourceUuid);
    request.setQueryParam("resource_type", options?.resourceType);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/users/{user_id}/grants`. */
  public listOrganizationUserGrants(
    organizationId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Grant[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/users/{user_id}/grants"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GrantSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/users/{user_id}/grants`. */
  public createOrganizationUserGrant(
    organizationId: string,
    userId: string,
    createGrantRequestBody: CreateGrantRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Grant> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/users/{user_id}/grants"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setBody(CreateGrantRequestBodySerializer.serialize(createGrantRequestBody));
    return request.send(this.requestCtx, GrantSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings`. */
  public listOrganizationUserRoleBindings(
    userId: string,
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<MemberRoleBinding[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/users/{user_id}/role-bindings"
    );

    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          MemberRoleBindingSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/users/{user_id}/roles`. */
  public listOrganizationUserRoles(
    userId: string,
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Role[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/users/{user_id}/roles"
    );

    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RoleSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`. */
  public updateOrganizationUserRole(
    userId: string,
    roleId: string,
    organizationId: string,
    options?: AuthorizationUpdateOrganizationUserRoleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}"
    );

    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("scope_path", options?.scopePath);
    request.setQueryParam("resource_uuid", options?.resourceUuid);
    request.setQueryParam("resource_type", options?.resourceType);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`. */
  public deleteOrganizationUserRole(
    userId: string,
    roleId: string,
    organizationId: string,
    options?: AuthorizationDeleteOrganizationUserRoleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}"
    );

    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("scope_path", options?.scopePath);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/permissions`. */
  public listPermissions(
    requestOptions?: RequestOptions
  ): APIPromise<PermissionCatalogEntry[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/permissions");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PermissionCatalogEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/resource-families`. */
  public listResourceFamilies(
    requestOptions?: RequestOptions
  ): APIPromise<ResourceFamily[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/resource-families");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ResourceFamilySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/roles`. */
  public listRoles(
    options: AuthorizationListRolesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ListRolesResponseData> {
    const request = new HyperfluidRequest("GET", "/api/v1/roles");

    request.setQueryParam("name", options?.name);
    request.setQueryParam("organization_id", options.organizationId);
    return request.send(
      this.requestCtx,
      ListRolesResponseDataSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/roles`. */
  public createRole(
    createRoleRequestBody: CreateRoleRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Role> {
    const request = new HyperfluidRequest("POST", "/api/v1/roles");

    request.setBody(CreateRoleRequestBodySerializer.serialize(createRoleRequestBody));
    return request.send(this.requestCtx, RoleSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/roles/{role_id}`. */
  public retrieveRole(roleId: string, requestOptions?: RequestOptions): APIPromise<Role> {
    const request = new HyperfluidRequest("GET", "/api/v1/roles/{role_id}");

    request.setStyledPathParam("role_id", roleId, "simple", false);
    return request.send(this.requestCtx, RoleSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/roles/{role_id}`. */
  public updateRole(
    roleId: string,
    updateRoleRequestBody: UpdateRoleRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Role> {
    const request = new HyperfluidRequest("PUT", "/api/v1/roles/{role_id}");

    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setBody(UpdateRoleRequestBodySerializer.serialize(updateRoleRequestBody));
    return request.send(this.requestCtx, RoleSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/roles/{role_id}`. */
  public deleteRole(roleId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest("DELETE", "/api/v1/roles/{role_id}");

    request.setStyledPathParam("role_id", roleId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/roles/{role_id}/permissions`. */
  public listRolePermissions(
    roleId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PermissionCatalogEntry[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/roles/{role_id}/permissions");

    request.setStyledPathParam("role_id", roleId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PermissionCatalogEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `PUT /api/v1/roles/{role_id}/permissions`. */
  public updateRolePermissions(
    roleId: string,
    setRolePermissionsRequestBody: SetRolePermissionsRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("PUT", "/api/v1/roles/{role_id}/permissions");

    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setBody(
      SetRolePermissionsRequestBodySerializer.serialize(setRolePermissionsRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/roles/{role_id}/permissions/{permission_id}`. */
  public updateRolePermission(
    roleId: string,
    permissionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/roles/{role_id}/permissions/{permission_id}"
    );

    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setStyledPathParam("permission_id", permissionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/roles/{role_id}/permissions/{permission_id}`. */
  public deleteRolePermission(
    roleId: string,
    permissionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/roles/{role_id}/permissions/{permission_id}"
    );

    request.setStyledPathParam("role_id", roleId, "simple", false);
    request.setStyledPathParam("permission_id", permissionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
