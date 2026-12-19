# this file is @generated
"""Authorization API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    AccessBinding,
    AccessCheckItem,
    AccessCheckRequestBody,
    AccessCheckResult,
    AddGroupMemberRequestBody,
    Condition,
    CreateGrantRequestBody,
    CreateGroupRequestBody,
    CreateOrganizationPolicyRequestBody,
    CreateRoleRequestBody,
    Effect,
    EffectLiteral,
    Grant,
    Group,
    GroupMember,
    ListRolesResponseData,
    MemberRoleBinding,
    OrganizationPolicy,
    PermissionCatalogEntry,
    ResolvedGrant,
    ResourceFamily,
    Role,
    RoleChangePreview,
    SetRolePermissionsRequestBody,
    UpdateGroupRequestBody,
    UpdateRoleRequestBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)

if t.TYPE_CHECKING:
    from ..models import (
        AccessCheckItemParam,
        ConditionParam,
    )


class AsyncAuthorization(ApiBaseAsync):
    """Authorization API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAuthorizationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAuthorizationWithRawResponse(self)

    async def list_organization_access(
        self,
        organization_id: UUID,
        *,
        scope_path: str,
        include_inherited: bool | None = None,
        include_descendants: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccessBinding]:
        """`GET /api/v1/organizations/{organization_id}/access`.

        :param scope_path: The resource's path in the org tree (e.g. a harbor slug `team-a`).
        :param include_inherited: When `true`, also return the bindings that reach this resource through inheritance (org-wide, ancestor folders, covering wildcards), each flagged `inherited` — the GCP/Azure "inherited from a parent" rows. Defaults to `false`, returning only the bindings attached to exactly this path.
        :param include_descendants: When `true`, also return the bindings attached beneath this path (`scope_path/...`, wildcard patterns included). Defaults to `false`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "include_inherited": include_inherited,
                        "include_descendants": include_descendants,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[AccessBinding])

    async def check_access(
        self,
        organization_id: UUID,
        *,
        checks: t.Sequence[AccessCheckItem | AccessCheckItemParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccessCheckResult]:
        """`POST /api/v1/organizations/{organization_id}/access/check`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/access/check",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AccessCheckRequestBody(
                        checks=checks,
                    ),
                    AccessCheckRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[AccessCheckResult])

    async def delete_organization_grant(
        self,
        organization_id: UUID,
        grant_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/grants/{grant_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "grant_id": encode_path_param(
                        "grant_id", grant_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_organization_groups(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Group]:
        """`GET /api/v1/organizations/{organization_id}/groups`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Group])

    async def create_organization_group(
        self,
        organization_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Group:
        """`POST /api/v1/organizations/{organization_id}/groups`.

        :param name: Display name; unique within the organization."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGroupRequestBody(
                        description=description,
                        name=name,
                    ),
                    CreateGroupRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Group)

    async def retrieve_organization_group(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Group:
        """`GET /api/v1/organizations/{organization_id}/groups/{group_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Group)

    async def update_organization_group(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Group:
        """`PUT /api/v1/organizations/{organization_id}/groups/{group_id}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateGroupRequestBody(
                        description=description,
                        name=name,
                    ),
                    UpdateGroupRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Group)

    async def delete_organization_group(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/groups/{group_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_organization_group_grants(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Grant]:
        """`GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Grant])

    async def create_organization_group_grant(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        permission_id: UUID,
        effect: Effect | EffectLiteral | None = None,
        expires_at: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        resource_uuid: UUID | None | Unset = UNSET,
        scope_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Grant:
        """`POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants`.

        :param expires_at: When an `allow` ends. Omit for a grant that lasts until it is revoked. At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`).
        :param reason: Why access is given, recorded with the change (at most 2000 characters).
        :param resource_uuid: Optional exact-resource anchor: the immutable DB id of the one resource this grant targets. Set it (with `scope_path` = that resource's exact path, no wildcard) for a grant managed from the resource itself — it then survives a slug rename and is cascade-removed when the resource is deleted. Omit for a path/pattern grant.
        :param scope_path: Optional scope: a path in the org resource tree (exact, an ancestor folder, or a `*`-suffixed wildcard), interpreted within the permission's own resource family. Omit (or empty) for an org-wide grant. The resource *type* is derived from `permission_id` — never sent — so a grant's type can't drift from the permission it gates."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGrantRequestBody(
                        effect=effect,
                        expires_at=expires_at,
                        permission_id=permission_id,
                        reason=reason,
                        resource_uuid=resource_uuid,
                        scope_path=scope_path,
                    ),
                    CreateGrantRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Grant)

    async def list_organization_group_members(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[GroupMember]:
        """`GET /api/v1/organizations/{organization_id}/groups/{group_id}/members`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/members",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[GroupMember])

    async def create_organization_group_member(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        principal_id: UUID,
        principal_type: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/groups/{group_id}/members`.

        :param principal_type: `user` | `service_account`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/members",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddGroupMemberRequestBody(
                        principal_id=principal_id,
                        principal_type=principal_type,
                    ),
                    AddGroupMemberRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def delete_organization_group_member(
        self,
        organization_id: UUID,
        group_id: UUID,
        principal_type: str,
        principal_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                    "principal_type": principal_type,
                    "principal_id": encode_path_param(
                        "principal_id", principal_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def update_organization_group_role(
        self,
        organization_id: UUID,
        group_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def delete_organization_group_role(
        self,
        organization_id: UUID,
        group_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_organization_organization_policies(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[OrganizationPolicy]:
        """`GET /api/v1/organizations/{organization_id}/organization-policies`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/organization-policies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[OrganizationPolicy])

    async def create_organization_organization_policy(
        self,
        organization_id: UUID,
        *,
        action: str,
        resource_id: str,
        description: str | None | Unset = UNSET,
        requirements: t.Sequence[Condition | ConditionParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationPolicy:
        """`POST /api/v1/organizations/{organization_id}/organization-policies`.

        :param action: Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*` wildcard (`secret:*`). The resource family is derived from its prefix.
        :param requirements: Conditions that must ALL hold for access; otherwise the guardrail denies. Keys include the principal's `role`, RLS attributes, and request context.
        :param resource_id: Resource id pattern within the family: exact, ancestor folder, or a `*`-suffixed wildcard (e.g. `prod/asia/*`)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/organization-policies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateOrganizationPolicyRequestBody(
                        action=action,
                        description=description,
                        requirements=requirements,
                        resource_id=resource_id,
                    ),
                    CreateOrganizationPolicyRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OrganizationPolicy)

    async def delete_organization_organization_policy(
        self,
        organization_id: UUID,
        policy_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/organization-policies/{policy_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "policy_id": encode_path_param(
                        "policy_id", policy_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_organization_principal_groups(
        self,
        organization_id: UUID,
        principal_type: str,
        principal_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Group]:
        """`GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "principal_type": principal_type,
                    "principal_id": encode_path_param(
                        "principal_id", principal_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Group])

    async def list_organization_principal_resolved_access(
        self,
        organization_id: UUID,
        principal_type: str,
        principal_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ResolvedGrant]:
        """`GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "principal_type": principal_type,
                    "principal_id": encode_path_param(
                        "principal_id", principal_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[ResolvedGrant])

    async def preview_role_change(
        self,
        organization_id: UUID,
        role_id: UUID,
        *,
        add: str | None = None,
        remove: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RoleChangePreview:
        """`GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview`.

        :param add: Permission ids the edit adds, separated by commas.
        :param remove: Permission ids the edit removes, separated by commas."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/roles/{role_id}/change-preview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "add": add,
                        "remove": remove,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, RoleChangePreview)

    async def list_organization_service_account_grants(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Grant]:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Grant])

    async def create_organization_service_account_grant(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        permission_id: UUID,
        effect: Effect | EffectLiteral | None = None,
        expires_at: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        resource_uuid: UUID | None | Unset = UNSET,
        scope_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Grant:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`.

        :param expires_at: When an `allow` ends. Omit for a grant that lasts until it is revoked. At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`).
        :param reason: Why access is given, recorded with the change (at most 2000 characters).
        :param resource_uuid: Optional exact-resource anchor: the immutable DB id of the one resource this grant targets. Set it (with `scope_path` = that resource's exact path, no wildcard) for a grant managed from the resource itself — it then survives a slug rename and is cascade-removed when the resource is deleted. Omit for a path/pattern grant.
        :param scope_path: Optional scope: a path in the org resource tree (exact, an ancestor folder, or a `*`-suffixed wildcard), interpreted within the permission's own resource family. Omit (or empty) for an org-wide grant. The resource *type* is derived from `permission_id` — never sent — so a grant's type can't drift from the permission it gates."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGrantRequestBody(
                        effect=effect,
                        expires_at=expires_at,
                        permission_id=permission_id,
                        reason=reason,
                        resource_uuid=resource_uuid,
                        scope_path=scope_path,
                    ),
                    CreateGrantRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Grant)

    async def update_organization_service_account_role(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def delete_organization_service_account_role(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_organization_user_grants(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Grant]:
        """`GET /api/v1/organizations/{organization_id}/users/{user_id}/grants`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Grant])

    async def create_organization_user_grant(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        permission_id: UUID,
        effect: Effect | EffectLiteral | None = None,
        expires_at: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        resource_uuid: UUID | None | Unset = UNSET,
        scope_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Grant:
        """`POST /api/v1/organizations/{organization_id}/users/{user_id}/grants`.

        :param expires_at: When an `allow` ends. Omit for a grant that lasts until it is revoked. At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`).
        :param reason: Why access is given, recorded with the change (at most 2000 characters).
        :param resource_uuid: Optional exact-resource anchor: the immutable DB id of the one resource this grant targets. Set it (with `scope_path` = that resource's exact path, no wildcard) for a grant managed from the resource itself — it then survives a slug rename and is cascade-removed when the resource is deleted. Omit for a path/pattern grant.
        :param scope_path: Optional scope: a path in the org resource tree (exact, an ancestor folder, or a `*`-suffixed wildcard), interpreted within the permission's own resource family. Omit (or empty) for an org-wide grant. The resource *type* is derived from `permission_id` — never sent — so a grant's type can't drift from the permission it gates."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    CreateGrantRequestBody(
                        effect=effect,
                        expires_at=expires_at,
                        permission_id=permission_id,
                        reason=reason,
                        resource_uuid=resource_uuid,
                        scope_path=scope_path,
                    ),
                    CreateGrantRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Grant)

    async def list_organization_user_role_bindings(
        self,
        user_id: UUID,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[MemberRoleBinding]:
        """`GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/role-bindings",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[MemberRoleBinding])

    async def list_organization_user_roles(
        self,
        user_id: UUID,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Role]:
        """`GET /api/v1/organizations/{organization_id}/users/{user_id}/roles`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/roles",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Role])

    async def update_organization_user_role(
        self,
        user_id: UUID,
        role_id: UUID,
        organization_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant ("Editor on this secret") applies only its same-family permissions. Only valid with an exact `scope_path`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def delete_organization_user_role(
        self,
        user_id: UUID,
        role_id: UUID,
        organization_id: UUID,
        *,
        scope_path: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_permissions(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PermissionCatalogEntry]:
        """`GET /api/v1/permissions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/permissions",
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[PermissionCatalogEntry])

    async def list_resource_families(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ResourceFamily]:
        """`GET /api/v1/resource-families`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/resource-families",
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[ResourceFamily])

    async def list_roles(
        self,
        *,
        organization_id: UUID,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListRolesResponseData:
        """`GET /api/v1/roles`.

        :param name: Case-insensitive substring filter on the role name."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/roles",
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "organization_id": organization_id,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListRolesResponseData)

    async def create_role(
        self,
        *,
        name: str,
        organization_id: UUID,
        color: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Role:
        """`POST /api/v1/roles`.

        :param name: Role name, unique within the organization. System role names are reserved."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/roles",
                json_body=to_json_value(
                    CreateRoleRequestBody(
                        color=color,
                        description=description,
                        name=name,
                        organization_id=organization_id,
                    ),
                    CreateRoleRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Role)

    async def retrieve_role(
        self,
        role_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Role:
        """`GET /api/v1/roles/{role_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/roles/{role_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Role)

    async def update_role(
        self,
        role_id: UUID,
        *,
        name: str,
        color: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Role:
        """`PUT /api/v1/roles/{role_id}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/roles/{role_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateRoleRequestBody(
                        color=color,
                        description=description,
                        name=name,
                    ),
                    UpdateRoleRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Role)

    async def delete_role(
        self,
        role_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/roles/{role_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/roles/{role_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def list_role_permissions(
        self,
        role_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PermissionCatalogEntry]:
        """`GET /api/v1/roles/{role_id}/permissions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/roles/{role_id}/permissions",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[PermissionCatalogEntry])

    async def update_role_permissions(
        self,
        role_id: UUID,
        *,
        permission_ids: list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/roles/{role_id}/permissions`.

        :param permission_ids: The complete set of permission ids the role should hold after the save."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/roles/{role_id}/permissions",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                json_body=to_json_value(
                    SetRolePermissionsRequestBody(
                        permission_ids=permission_ids,
                    ),
                    SetRolePermissionsRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def update_role_permission(
        self,
        role_id: UUID,
        permission_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/roles/{role_id}/permissions/{permission_id}`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/roles/{role_id}/permissions/{permission_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "permission_id": encode_path_param(
                        "permission_id", permission_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def delete_role_permission(
        self,
        role_id: UUID,
        permission_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/roles/{role_id}/permissions/{permission_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/roles/{role_id}/permissions/{permission_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "permission_id": encode_path_param(
                        "permission_id", permission_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )


class AsyncAuthorizationWithRawResponse:
    """The methods of :class:`AsyncAuthorization`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAuthorization) -> None:
        self.list_organization_access = async_to_raw_response_wrapper(
            resource.list_organization_access
        )
        self.check_access = async_to_raw_response_wrapper(resource.check_access)
        self.delete_organization_grant = async_to_raw_response_wrapper(
            resource.delete_organization_grant
        )
        self.list_organization_groups = async_to_raw_response_wrapper(
            resource.list_organization_groups
        )
        self.create_organization_group = async_to_raw_response_wrapper(
            resource.create_organization_group
        )
        self.retrieve_organization_group = async_to_raw_response_wrapper(
            resource.retrieve_organization_group
        )
        self.update_organization_group = async_to_raw_response_wrapper(
            resource.update_organization_group
        )
        self.delete_organization_group = async_to_raw_response_wrapper(
            resource.delete_organization_group
        )
        self.list_organization_group_grants = async_to_raw_response_wrapper(
            resource.list_organization_group_grants
        )
        self.create_organization_group_grant = async_to_raw_response_wrapper(
            resource.create_organization_group_grant
        )
        self.list_organization_group_members = async_to_raw_response_wrapper(
            resource.list_organization_group_members
        )
        self.create_organization_group_member = async_to_raw_response_wrapper(
            resource.create_organization_group_member
        )
        self.delete_organization_group_member = async_to_raw_response_wrapper(
            resource.delete_organization_group_member
        )
        self.update_organization_group_role = async_to_raw_response_wrapper(
            resource.update_organization_group_role
        )
        self.delete_organization_group_role = async_to_raw_response_wrapper(
            resource.delete_organization_group_role
        )
        self.list_organization_organization_policies = async_to_raw_response_wrapper(
            resource.list_organization_organization_policies
        )
        self.create_organization_organization_policy = async_to_raw_response_wrapper(
            resource.create_organization_organization_policy
        )
        self.delete_organization_organization_policy = async_to_raw_response_wrapper(
            resource.delete_organization_organization_policy
        )
        self.list_organization_principal_groups = async_to_raw_response_wrapper(
            resource.list_organization_principal_groups
        )
        self.list_organization_principal_resolved_access = (
            async_to_raw_response_wrapper(
                resource.list_organization_principal_resolved_access
            )
        )
        self.preview_role_change = async_to_raw_response_wrapper(
            resource.preview_role_change
        )
        self.list_organization_service_account_grants = async_to_raw_response_wrapper(
            resource.list_organization_service_account_grants
        )
        self.create_organization_service_account_grant = async_to_raw_response_wrapper(
            resource.create_organization_service_account_grant
        )
        self.update_organization_service_account_role = async_to_raw_response_wrapper(
            resource.update_organization_service_account_role
        )
        self.delete_organization_service_account_role = async_to_raw_response_wrapper(
            resource.delete_organization_service_account_role
        )
        self.list_organization_user_grants = async_to_raw_response_wrapper(
            resource.list_organization_user_grants
        )
        self.create_organization_user_grant = async_to_raw_response_wrapper(
            resource.create_organization_user_grant
        )
        self.list_organization_user_role_bindings = async_to_raw_response_wrapper(
            resource.list_organization_user_role_bindings
        )
        self.list_organization_user_roles = async_to_raw_response_wrapper(
            resource.list_organization_user_roles
        )
        self.update_organization_user_role = async_to_raw_response_wrapper(
            resource.update_organization_user_role
        )
        self.delete_organization_user_role = async_to_raw_response_wrapper(
            resource.delete_organization_user_role
        )
        self.list_permissions = async_to_raw_response_wrapper(resource.list_permissions)
        self.list_resource_families = async_to_raw_response_wrapper(
            resource.list_resource_families
        )
        self.list_roles = async_to_raw_response_wrapper(resource.list_roles)
        self.create_role = async_to_raw_response_wrapper(resource.create_role)
        self.retrieve_role = async_to_raw_response_wrapper(resource.retrieve_role)
        self.update_role = async_to_raw_response_wrapper(resource.update_role)
        self.delete_role = async_to_raw_response_wrapper(resource.delete_role)
        self.list_role_permissions = async_to_raw_response_wrapper(
            resource.list_role_permissions
        )
        self.update_role_permissions = async_to_raw_response_wrapper(
            resource.update_role_permissions
        )
        self.update_role_permission = async_to_raw_response_wrapper(
            resource.update_role_permission
        )
        self.delete_role_permission = async_to_raw_response_wrapper(
            resource.delete_role_permission
        )


class Authorization(ApiBaseSync):
    """Authorization API."""

    @property
    def with_raw_response(self) -> AuthorizationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AuthorizationWithRawResponse(self)

    def list_organization_access(
        self,
        organization_id: UUID,
        *,
        scope_path: str,
        include_inherited: bool | None = None,
        include_descendants: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccessBinding]:
        """`GET /api/v1/organizations/{organization_id}/access`.

        :param scope_path: The resource's path in the org tree (e.g. a harbor slug `team-a`).
        :param include_inherited: When `true`, also return the bindings that reach this resource through inheritance (org-wide, ancestor folders, covering wildcards), each flagged `inherited` — the GCP/Azure "inherited from a parent" rows. Defaults to `false`, returning only the bindings attached to exactly this path.
        :param include_descendants: When `true`, also return the bindings attached beneath this path (`scope_path/...`, wildcard patterns included). Defaults to `false`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "include_inherited": include_inherited,
                        "include_descendants": include_descendants,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[AccessBinding])

    def check_access(
        self,
        organization_id: UUID,
        *,
        checks: t.Sequence[AccessCheckItem | AccessCheckItemParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccessCheckResult]:
        """`POST /api/v1/organizations/{organization_id}/access/check`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/access/check",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AccessCheckRequestBody(
                        checks=checks,
                    ),
                    AccessCheckRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[AccessCheckResult])

    def delete_organization_grant(
        self,
        organization_id: UUID,
        grant_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/grants/{grant_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "grant_id": encode_path_param(
                        "grant_id", grant_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_organization_groups(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Group]:
        """`GET /api/v1/organizations/{organization_id}/groups`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Group])

    def create_organization_group(
        self,
        organization_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Group:
        """`POST /api/v1/organizations/{organization_id}/groups`.

        :param name: Display name; unique within the organization."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGroupRequestBody(
                        description=description,
                        name=name,
                    ),
                    CreateGroupRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Group)

    def retrieve_organization_group(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Group:
        """`GET /api/v1/organizations/{organization_id}/groups/{group_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Group)

    def update_organization_group(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Group:
        """`PUT /api/v1/organizations/{organization_id}/groups/{group_id}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateGroupRequestBody(
                        description=description,
                        name=name,
                    ),
                    UpdateGroupRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Group)

    def delete_organization_group(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/groups/{group_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_organization_group_grants(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Grant]:
        """`GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Grant])

    def create_organization_group_grant(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        permission_id: UUID,
        effect: Effect | EffectLiteral | None = None,
        expires_at: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        resource_uuid: UUID | None | Unset = UNSET,
        scope_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Grant:
        """`POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants`.

        :param expires_at: When an `allow` ends. Omit for a grant that lasts until it is revoked. At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`).
        :param reason: Why access is given, recorded with the change (at most 2000 characters).
        :param resource_uuid: Optional exact-resource anchor: the immutable DB id of the one resource this grant targets. Set it (with `scope_path` = that resource's exact path, no wildcard) for a grant managed from the resource itself — it then survives a slug rename and is cascade-removed when the resource is deleted. Omit for a path/pattern grant.
        :param scope_path: Optional scope: a path in the org resource tree (exact, an ancestor folder, or a `*`-suffixed wildcard), interpreted within the permission's own resource family. Omit (or empty) for an org-wide grant. The resource *type* is derived from `permission_id` — never sent — so a grant's type can't drift from the permission it gates."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGrantRequestBody(
                        effect=effect,
                        expires_at=expires_at,
                        permission_id=permission_id,
                        reason=reason,
                        resource_uuid=resource_uuid,
                        scope_path=scope_path,
                    ),
                    CreateGrantRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Grant)

    def list_organization_group_members(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[GroupMember]:
        """`GET /api/v1/organizations/{organization_id}/groups/{group_id}/members`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/members",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[GroupMember])

    def create_organization_group_member(
        self,
        organization_id: UUID,
        group_id: UUID,
        *,
        principal_id: UUID,
        principal_type: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/groups/{group_id}/members`.

        :param principal_type: `user` | `service_account`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/members",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddGroupMemberRequestBody(
                        principal_id=principal_id,
                        principal_type=principal_type,
                    ),
                    AddGroupMemberRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def delete_organization_group_member(
        self,
        organization_id: UUID,
        group_id: UUID,
        principal_type: str,
        principal_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                    "principal_type": principal_type,
                    "principal_id": encode_path_param(
                        "principal_id", principal_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def update_organization_group_role(
        self,
        organization_id: UUID,
        group_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def delete_organization_group_role(
        self,
        organization_id: UUID,
        group_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "group_id": encode_path_param(
                        "group_id", group_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_organization_organization_policies(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[OrganizationPolicy]:
        """`GET /api/v1/organizations/{organization_id}/organization-policies`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/organization-policies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[OrganizationPolicy])

    def create_organization_organization_policy(
        self,
        organization_id: UUID,
        *,
        action: str,
        resource_id: str,
        description: str | None | Unset = UNSET,
        requirements: t.Sequence[Condition | ConditionParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationPolicy:
        """`POST /api/v1/organizations/{organization_id}/organization-policies`.

        :param action: Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*` wildcard (`secret:*`). The resource family is derived from its prefix.
        :param requirements: Conditions that must ALL hold for access; otherwise the guardrail denies. Keys include the principal's `role`, RLS attributes, and request context.
        :param resource_id: Resource id pattern within the family: exact, ancestor folder, or a `*`-suffixed wildcard (e.g. `prod/asia/*`)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/organization-policies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateOrganizationPolicyRequestBody(
                        action=action,
                        description=description,
                        requirements=requirements,
                        resource_id=resource_id,
                    ),
                    CreateOrganizationPolicyRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OrganizationPolicy)

    def delete_organization_organization_policy(
        self,
        organization_id: UUID,
        policy_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/organization-policies/{policy_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "policy_id": encode_path_param(
                        "policy_id", policy_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_organization_principal_groups(
        self,
        organization_id: UUID,
        principal_type: str,
        principal_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Group]:
        """`GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "principal_type": principal_type,
                    "principal_id": encode_path_param(
                        "principal_id", principal_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Group])

    def list_organization_principal_resolved_access(
        self,
        organization_id: UUID,
        principal_type: str,
        principal_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ResolvedGrant]:
        """`GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "principal_type": principal_type,
                    "principal_id": encode_path_param(
                        "principal_id", principal_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[ResolvedGrant])

    def preview_role_change(
        self,
        organization_id: UUID,
        role_id: UUID,
        *,
        add: str | None = None,
        remove: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RoleChangePreview:
        """`GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview`.

        :param add: Permission ids the edit adds, separated by commas.
        :param remove: Permission ids the edit removes, separated by commas."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/roles/{role_id}/change-preview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "add": add,
                        "remove": remove,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, RoleChangePreview)

    def list_organization_service_account_grants(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Grant]:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Grant])

    def create_organization_service_account_grant(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        permission_id: UUID,
        effect: Effect | EffectLiteral | None = None,
        expires_at: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        resource_uuid: UUID | None | Unset = UNSET,
        scope_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Grant:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`.

        :param expires_at: When an `allow` ends. Omit for a grant that lasts until it is revoked. At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`).
        :param reason: Why access is given, recorded with the change (at most 2000 characters).
        :param resource_uuid: Optional exact-resource anchor: the immutable DB id of the one resource this grant targets. Set it (with `scope_path` = that resource's exact path, no wildcard) for a grant managed from the resource itself — it then survives a slug rename and is cascade-removed when the resource is deleted. Omit for a path/pattern grant.
        :param scope_path: Optional scope: a path in the org resource tree (exact, an ancestor folder, or a `*`-suffixed wildcard), interpreted within the permission's own resource family. Omit (or empty) for an org-wide grant. The resource *type* is derived from `permission_id` — never sent — so a grant's type can't drift from the permission it gates."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGrantRequestBody(
                        effect=effect,
                        expires_at=expires_at,
                        permission_id=permission_id,
                        reason=reason,
                        resource_uuid=resource_uuid,
                        scope_path=scope_path,
                    ),
                    CreateGrantRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Grant)

    def update_organization_service_account_role(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def delete_organization_service_account_role(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        role_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant applies only its same-family permissions. Only valid with an exact `scope_path`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_organization_user_grants(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Grant]:
        """`GET /api/v1/organizations/{organization_id}/users/{user_id}/grants`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Grant])

    def create_organization_user_grant(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        permission_id: UUID,
        effect: Effect | EffectLiteral | None = None,
        expires_at: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        resource_uuid: UUID | None | Unset = UNSET,
        scope_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Grant:
        """`POST /api/v1/organizations/{organization_id}/users/{user_id}/grants`.

        :param expires_at: When an `allow` ends. Omit for a grant that lasts until it is revoked. At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`).
        :param reason: Why access is given, recorded with the change (at most 2000 characters).
        :param resource_uuid: Optional exact-resource anchor: the immutable DB id of the one resource this grant targets. Set it (with `scope_path` = that resource's exact path, no wildcard) for a grant managed from the resource itself — it then survives a slug rename and is cascade-removed when the resource is deleted. Omit for a path/pattern grant.
        :param scope_path: Optional scope: a path in the org resource tree (exact, an ancestor folder, or a `*`-suffixed wildcard), interpreted within the permission's own resource family. Omit (or empty) for an org-wide grant. The resource *type* is derived from `permission_id` — never sent — so a grant's type can't drift from the permission it gates."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/grants",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    CreateGrantRequestBody(
                        effect=effect,
                        expires_at=expires_at,
                        permission_id=permission_id,
                        reason=reason,
                        resource_uuid=resource_uuid,
                        scope_path=scope_path,
                    ),
                    CreateGrantRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Grant)

    def list_organization_user_role_bindings(
        self,
        user_id: UUID,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[MemberRoleBinding]:
        """`GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/role-bindings",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[MemberRoleBinding])

    def list_organization_user_roles(
        self,
        user_id: UUID,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Role]:
        """`GET /api/v1/organizations/{organization_id}/users/{user_id}/roles`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/roles",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Role])

    def update_organization_user_role(
        self,
        user_id: UUID,
        role_id: UUID,
        organization_id: UUID,
        *,
        scope_path: str | None = None,
        resource_uuid: UUID | None = None,
        resource_type: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`.

        :param resource_type: Resource family of the bound resource (e.g. `secret`). Filters the role bundle to that family so a scoped role grant ("Editor on this secret") applies only its same-family permissions. Only valid with an exact `scope_path`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                        "resource_uuid": resource_uuid,
                        "resource_type": resource_type,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def delete_organization_user_role(
        self,
        user_id: UUID,
        role_id: UUID,
        organization_id: UUID,
        *,
        scope_path: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}",
                path_params={
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope_path": scope_path,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_permissions(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PermissionCatalogEntry]:
        """`GET /api/v1/permissions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/permissions",
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[PermissionCatalogEntry])

    def list_resource_families(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ResourceFamily]:
        """`GET /api/v1/resource-families`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/resource-families",
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[ResourceFamily])

    def list_roles(
        self,
        *,
        organization_id: UUID,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListRolesResponseData:
        """`GET /api/v1/roles`.

        :param name: Case-insensitive substring filter on the role name."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/roles",
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "organization_id": organization_id,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListRolesResponseData)

    def create_role(
        self,
        *,
        name: str,
        organization_id: UUID,
        color: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Role:
        """`POST /api/v1/roles`.

        :param name: Role name, unique within the organization. System role names are reserved."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/roles",
                json_body=to_json_value(
                    CreateRoleRequestBody(
                        color=color,
                        description=description,
                        name=name,
                        organization_id=organization_id,
                    ),
                    CreateRoleRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Role)

    def retrieve_role(
        self,
        role_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Role:
        """`GET /api/v1/roles/{role_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/roles/{role_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Role)

    def update_role(
        self,
        role_id: UUID,
        *,
        name: str,
        color: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Role:
        """`PUT /api/v1/roles/{role_id}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/roles/{role_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateRoleRequestBody(
                        color=color,
                        description=description,
                        name=name,
                    ),
                    UpdateRoleRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Role)

    def delete_role(
        self,
        role_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/roles/{role_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/roles/{role_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def list_role_permissions(
        self,
        role_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PermissionCatalogEntry]:
        """`GET /api/v1/roles/{role_id}/permissions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/roles/{role_id}/permissions",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[PermissionCatalogEntry])

    def update_role_permissions(
        self,
        role_id: UUID,
        *,
        permission_ids: list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/roles/{role_id}/permissions`.

        :param permission_ids: The complete set of permission ids the role should hold after the save."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/roles/{role_id}/permissions",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                },
                json_body=to_json_value(
                    SetRolePermissionsRequestBody(
                        permission_ids=permission_ids,
                    ),
                    SetRolePermissionsRequestBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def update_role_permission(
        self,
        role_id: UUID,
        permission_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/roles/{role_id}/permissions/{permission_id}`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/roles/{role_id}/permissions/{permission_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "permission_id": encode_path_param(
                        "permission_id", permission_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def delete_role_permission(
        self,
        role_id: UUID,
        permission_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/roles/{role_id}/permissions/{permission_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/roles/{role_id}/permissions/{permission_id}",
                path_params={
                    "role_id": encode_path_param("role_id", role_id, "simple", False),
                    "permission_id": encode_path_param(
                        "permission_id", permission_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )


class AuthorizationWithRawResponse:
    """The methods of :class:`Authorization`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Authorization) -> None:
        self.list_organization_access = to_raw_response_wrapper(
            resource.list_organization_access
        )
        self.check_access = to_raw_response_wrapper(resource.check_access)
        self.delete_organization_grant = to_raw_response_wrapper(
            resource.delete_organization_grant
        )
        self.list_organization_groups = to_raw_response_wrapper(
            resource.list_organization_groups
        )
        self.create_organization_group = to_raw_response_wrapper(
            resource.create_organization_group
        )
        self.retrieve_organization_group = to_raw_response_wrapper(
            resource.retrieve_organization_group
        )
        self.update_organization_group = to_raw_response_wrapper(
            resource.update_organization_group
        )
        self.delete_organization_group = to_raw_response_wrapper(
            resource.delete_organization_group
        )
        self.list_organization_group_grants = to_raw_response_wrapper(
            resource.list_organization_group_grants
        )
        self.create_organization_group_grant = to_raw_response_wrapper(
            resource.create_organization_group_grant
        )
        self.list_organization_group_members = to_raw_response_wrapper(
            resource.list_organization_group_members
        )
        self.create_organization_group_member = to_raw_response_wrapper(
            resource.create_organization_group_member
        )
        self.delete_organization_group_member = to_raw_response_wrapper(
            resource.delete_organization_group_member
        )
        self.update_organization_group_role = to_raw_response_wrapper(
            resource.update_organization_group_role
        )
        self.delete_organization_group_role = to_raw_response_wrapper(
            resource.delete_organization_group_role
        )
        self.list_organization_organization_policies = to_raw_response_wrapper(
            resource.list_organization_organization_policies
        )
        self.create_organization_organization_policy = to_raw_response_wrapper(
            resource.create_organization_organization_policy
        )
        self.delete_organization_organization_policy = to_raw_response_wrapper(
            resource.delete_organization_organization_policy
        )
        self.list_organization_principal_groups = to_raw_response_wrapper(
            resource.list_organization_principal_groups
        )
        self.list_organization_principal_resolved_access = to_raw_response_wrapper(
            resource.list_organization_principal_resolved_access
        )
        self.preview_role_change = to_raw_response_wrapper(resource.preview_role_change)
        self.list_organization_service_account_grants = to_raw_response_wrapper(
            resource.list_organization_service_account_grants
        )
        self.create_organization_service_account_grant = to_raw_response_wrapper(
            resource.create_organization_service_account_grant
        )
        self.update_organization_service_account_role = to_raw_response_wrapper(
            resource.update_organization_service_account_role
        )
        self.delete_organization_service_account_role = to_raw_response_wrapper(
            resource.delete_organization_service_account_role
        )
        self.list_organization_user_grants = to_raw_response_wrapper(
            resource.list_organization_user_grants
        )
        self.create_organization_user_grant = to_raw_response_wrapper(
            resource.create_organization_user_grant
        )
        self.list_organization_user_role_bindings = to_raw_response_wrapper(
            resource.list_organization_user_role_bindings
        )
        self.list_organization_user_roles = to_raw_response_wrapper(
            resource.list_organization_user_roles
        )
        self.update_organization_user_role = to_raw_response_wrapper(
            resource.update_organization_user_role
        )
        self.delete_organization_user_role = to_raw_response_wrapper(
            resource.delete_organization_user_role
        )
        self.list_permissions = to_raw_response_wrapper(resource.list_permissions)
        self.list_resource_families = to_raw_response_wrapper(
            resource.list_resource_families
        )
        self.list_roles = to_raw_response_wrapper(resource.list_roles)
        self.create_role = to_raw_response_wrapper(resource.create_role)
        self.retrieve_role = to_raw_response_wrapper(resource.retrieve_role)
        self.update_role = to_raw_response_wrapper(resource.update_role)
        self.delete_role = to_raw_response_wrapper(resource.delete_role)
        self.list_role_permissions = to_raw_response_wrapper(
            resource.list_role_permissions
        )
        self.update_role_permissions = to_raw_response_wrapper(
            resource.update_role_permissions
        )
        self.update_role_permission = to_raw_response_wrapper(
            resource.update_role_permission
        )
        self.delete_role_permission = to_raw_response_wrapper(
            resource.delete_role_permission
        )
