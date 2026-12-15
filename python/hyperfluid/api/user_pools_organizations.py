# this file is @generated
"""User pools organizations API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ConnectionPreset,
    ConnectionPresetLiteral,
    CustomerOrganization,
    CustomerOrganizationUpdate,
    OrganizationConnectionSpec,
    OrganizationCreate,
    OrganizationPolicies,
    PageCustomerOrganization,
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
from .user_pools_organizations_invitations import (
    AsyncUserPoolsOrganizationsInvitations,
    AsyncUserPoolsOrganizationsInvitationsWithRawResponse,
    UserPoolsOrganizationsInvitations,
    UserPoolsOrganizationsInvitationsWithRawResponse,
)
from .user_pools_organizations_members import (
    AsyncUserPoolsOrganizationsMembers,
    AsyncUserPoolsOrganizationsMembersWithRawResponse,
    UserPoolsOrganizationsMembers,
    UserPoolsOrganizationsMembersWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        OrganizationPoliciesParam,
    )


class AsyncUserPoolsOrganizations(ApiBaseAsync):
    """User pools organizations API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUserPoolsOrganizationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUserPoolsOrganizationsWithRawResponse(self)

    @functools.cached_property
    def invitations(self) -> AsyncUserPoolsOrganizationsInvitations:
        """The invitations API."""
        return AsyncUserPoolsOrganizationsInvitations(self._cfg, self._httpx_client)

    @functools.cached_property
    def members(self) -> AsyncUserPoolsOrganizationsMembers:
        """The members API."""
        return AsyncUserPoolsOrganizationsMembers(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        search: str | None = None,
        first: int | None = None,
        max: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PageCustomerOrganization:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                query_params=serialize_query_params(
                    {
                        "search": search,
                        "first": first,
                        "max": max,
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
        return decode_response(response, PageCustomerOrganization)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        name: str,
        slug: str,
        domains: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                json_body=to_json_value(
                    OrganizationCreate(
                        domains=domains,
                        name=name,
                        slug=slug,
                    ),
                    OrganizationCreate,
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
        return decode_response(response, CustomerOrganization)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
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
        return decode_response(response, CustomerOrganization)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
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

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        domains: builtins.list[str] | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        policies: OrganizationPolicies
        | OrganizationPoliciesParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
                },
                json_body=to_json_value(
                    CustomerOrganizationUpdate(
                        domains=domains,
                        name=name,
                        policies=policies,
                    ),
                    CustomerOrganizationUpdate,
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
        return decode_response(response, CustomerOrganization)

    async def update_connection(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        client_id: str,
        client_secret: str,
        display_name: str,
        preset: ConnectionPreset | ConnectionPresetLiteral,
        issuer_url: str | None | Unset = UNSET,
        scopes: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
                },
                json_body=to_json_value(
                    OrganizationConnectionSpec(
                        client_id=client_id,
                        client_secret=client_secret,
                        display_name=display_name,
                        issuer_url=issuer_url,
                        preset=preset,
                        scopes=scopes,
                    ),
                    OrganizationConnectionSpec,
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
        return decode_response(response, CustomerOrganization)

    async def delete_connection(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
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
        return decode_response(response, CustomerOrganization)

    async def verify_domain(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        domain: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
                    "domain": domain,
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
        return decode_response(response, CustomerOrganization)


class AsyncUserPoolsOrganizationsWithRawResponse:
    """The methods of :class:`AsyncUserPoolsOrganizations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUserPoolsOrganizations) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.update_connection = async_to_raw_response_wrapper(
            resource.update_connection
        )
        self.delete_connection = async_to_raw_response_wrapper(
            resource.delete_connection
        )
        self.verify_domain = async_to_raw_response_wrapper(resource.verify_domain)

    @property
    def invitations(self) -> AsyncUserPoolsOrganizationsInvitationsWithRawResponse:
        """The invitations API."""
        return AsyncUserPoolsOrganizationsInvitationsWithRawResponse(
            self._resource.invitations
        )

    @property
    def members(self) -> AsyncUserPoolsOrganizationsMembersWithRawResponse:
        """The members API."""
        return AsyncUserPoolsOrganizationsMembersWithRawResponse(self._resource.members)


class UserPoolsOrganizations(ApiBaseSync):
    """User pools organizations API."""

    @property
    def with_raw_response(self) -> UserPoolsOrganizationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UserPoolsOrganizationsWithRawResponse(self)

    @functools.cached_property
    def invitations(self) -> UserPoolsOrganizationsInvitations:
        """The invitations API."""
        return UserPoolsOrganizationsInvitations(self._cfg, self._httpx_client)

    @functools.cached_property
    def members(self) -> UserPoolsOrganizationsMembers:
        """The members API."""
        return UserPoolsOrganizationsMembers(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        search: str | None = None,
        first: int | None = None,
        max: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PageCustomerOrganization:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                query_params=serialize_query_params(
                    {
                        "search": search,
                        "first": first,
                        "max": max,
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
        return decode_response(response, PageCustomerOrganization)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        name: str,
        slug: str,
        domains: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                json_body=to_json_value(
                    OrganizationCreate(
                        domains=domains,
                        name=name,
                        slug=slug,
                    ),
                    OrganizationCreate,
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
        return decode_response(response, CustomerOrganization)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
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
        return decode_response(response, CustomerOrganization)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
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

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        domains: builtins.list[str] | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        policies: OrganizationPolicies
        | OrganizationPoliciesParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
                },
                json_body=to_json_value(
                    CustomerOrganizationUpdate(
                        domains=domains,
                        name=name,
                        policies=policies,
                    ),
                    CustomerOrganizationUpdate,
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
        return decode_response(response, CustomerOrganization)

    def update_connection(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        client_id: str,
        client_secret: str,
        display_name: str,
        preset: ConnectionPreset | ConnectionPresetLiteral,
        issuer_url: str | None | Unset = UNSET,
        scopes: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
                },
                json_body=to_json_value(
                    OrganizationConnectionSpec(
                        client_id=client_id,
                        client_secret=client_secret,
                        display_name=display_name,
                        issuer_url=issuer_url,
                        preset=preset,
                        scopes=scopes,
                    ),
                    OrganizationConnectionSpec,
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
        return decode_response(response, CustomerOrganization)

    def delete_connection(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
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
        return decode_response(response, CustomerOrganization)

    def verify_domain(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        org_id: str,
        domain: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomerOrganization:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "org_id": org_id,
                    "domain": domain,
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
        return decode_response(response, CustomerOrganization)


class UserPoolsOrganizationsWithRawResponse:
    """The methods of :class:`UserPoolsOrganizations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UserPoolsOrganizations) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.update_connection = to_raw_response_wrapper(resource.update_connection)
        self.delete_connection = to_raw_response_wrapper(resource.delete_connection)
        self.verify_domain = to_raw_response_wrapper(resource.verify_domain)

    @property
    def invitations(self) -> UserPoolsOrganizationsInvitationsWithRawResponse:
        """The invitations API."""
        return UserPoolsOrganizationsInvitationsWithRawResponse(
            self._resource.invitations
        )

    @property
    def members(self) -> UserPoolsOrganizationsMembersWithRawResponse:
        """The members API."""
        return UserPoolsOrganizationsMembersWithRawResponse(self._resource.members)
