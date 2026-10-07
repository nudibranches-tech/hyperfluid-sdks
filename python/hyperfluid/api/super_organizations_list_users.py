# this file is @generated
"""Super organizations list users API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    UserWithRoles,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncSuperOrganizationsListUsers(ApiBaseAsync):
    """Super organizations list users API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperOrganizationsListUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperOrganizationsListUsersWithRawResponse(self)

    async def list_organization_users(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[UserWithRoles]:
        """`GET /api/v1/organizations/{organization_id}/users`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users",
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
        return decode_response(response, list[UserWithRoles])


class AsyncSuperOrganizationsListUsersWithRawResponse:
    """The methods of :class:`AsyncSuperOrganizationsListUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperOrganizationsListUsers) -> None:
        self.list_organization_users = async_to_raw_response_wrapper(
            resource.list_organization_users
        )


class SuperOrganizationsListUsers(ApiBaseSync):
    """Super organizations list users API."""

    @property
    def with_raw_response(self) -> SuperOrganizationsListUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperOrganizationsListUsersWithRawResponse(self)

    def list_organization_users(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[UserWithRoles]:
        """`GET /api/v1/organizations/{organization_id}/users`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users",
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
        return decode_response(response, list[UserWithRoles])


class SuperOrganizationsListUsersWithRawResponse:
    """The methods of :class:`SuperOrganizationsListUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperOrganizationsListUsers) -> None:
        self.list_organization_users = to_raw_response_wrapper(
            resource.list_organization_users
        )
