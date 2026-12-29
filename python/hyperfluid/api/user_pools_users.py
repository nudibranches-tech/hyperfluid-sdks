# this file is @generated
"""User pools users API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PagePoolUser,
    PoolUser,
    UserInvite,
    UserUpdate,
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
    pass


class AsyncUserPoolsUsers(ApiBaseAsync):
    """User pools users API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUserPoolsUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUserPoolsUsersWithRawResponse(self)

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
    ) -> PagePoolUser:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users",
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
        return decode_response(response, PagePoolUser)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        email: str,
        client_id: str | None | Unset = UNSET,
        first_name: str | None | Unset = UNSET,
        last_name: str | None | Unset = UNSET,
        redirect_uri: str | None | Unset = UNSET,
        send_invitation: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PoolUser:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`.

        :param client_id: Client of the pool the email's "back to application" link returns to. Goes with `redirect_uri`: both or neither.
        :param redirect_uri: One of the redirect URIs registered on `client_id`, matched exactly.
        :param send_invitation: Email the invitation now. With `false` the account is only created and the invitation can be sent later with `POST /users/{user_id}/invitation`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users",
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
                    UserInvite(
                        client_id=client_id,
                        email=email,
                        first_name=first_name,
                        last_name=last_name,
                        redirect_uri=redirect_uri,
                        send_invitation=send_invitation,
                    ),
                    UserInvite,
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
        return decode_response(response, PoolUser)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        user_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "user_id": user_id,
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
        user_id: str,
        *,
        enabled: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PoolUser:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "user_id": user_id,
                },
                json_body=to_json_value(
                    UserUpdate(
                        enabled=enabled,
                    ),
                    UserUpdate,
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
        return decode_response(response, PoolUser)

    async def password_reset(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        user_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "user_id": user_id,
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


class AsyncUserPoolsUsersWithRawResponse:
    """The methods of :class:`AsyncUserPoolsUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUserPoolsUsers) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.password_reset = async_to_raw_response_wrapper(resource.password_reset)


class UserPoolsUsers(ApiBaseSync):
    """User pools users API."""

    @property
    def with_raw_response(self) -> UserPoolsUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UserPoolsUsersWithRawResponse(self)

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
    ) -> PagePoolUser:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users",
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
        return decode_response(response, PagePoolUser)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        email: str,
        client_id: str | None | Unset = UNSET,
        first_name: str | None | Unset = UNSET,
        last_name: str | None | Unset = UNSET,
        redirect_uri: str | None | Unset = UNSET,
        send_invitation: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PoolUser:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`.

        :param client_id: Client of the pool the email's "back to application" link returns to. Goes with `redirect_uri`: both or neither.
        :param redirect_uri: One of the redirect URIs registered on `client_id`, matched exactly.
        :param send_invitation: Email the invitation now. With `false` the account is only created and the invitation can be sent later with `POST /users/{user_id}/invitation`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users",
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
                    UserInvite(
                        client_id=client_id,
                        email=email,
                        first_name=first_name,
                        last_name=last_name,
                        redirect_uri=redirect_uri,
                        send_invitation=send_invitation,
                    ),
                    UserInvite,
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
        return decode_response(response, PoolUser)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        user_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "user_id": user_id,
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
        user_id: str,
        *,
        enabled: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PoolUser:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "user_id": user_id,
                },
                json_body=to_json_value(
                    UserUpdate(
                        enabled=enabled,
                    ),
                    UserUpdate,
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
        return decode_response(response, PoolUser)

    def password_reset(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        user_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "user_id": user_id,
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


class UserPoolsUsersWithRawResponse:
    """The methods of :class:`UserPoolsUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UserPoolsUsers) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.password_reset = to_raw_response_wrapper(resource.password_reset)
