# this file is @generated
"""User pools clients API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateUserPoolClientRequest,
    UpdateUserPoolClientRequest,
    UserPoolClientCredentials,
    UserPoolClientKind,
    UserPoolClientKindLiteral,
    UserPoolClientView,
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
)

if t.TYPE_CHECKING:
    pass


class AsyncUserPoolsClients(ApiBaseAsync):
    """User pools clients API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUserPoolsClientsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUserPoolsClientsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[UserPoolClientView]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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
        return decode_response(response, list[UserPoolClientView])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        kind: UserPoolClientKind | UserPoolClientKindLiteral,
        name: str,
        native: bool | None | Unset = UNSET,
        post_logout_redirect_uris: builtins.list[str] | None = None,
        redirect_uris: builtins.list[str] | None = None,
        scopes: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolClientView:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients",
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
                    CreateUserPoolClientRequest(
                        kind=kind,
                        name=name,
                        native=native,
                        post_logout_redirect_uris=post_logout_redirect_uris,
                        redirect_uris=redirect_uris,
                        scopes=scopes,
                    ),
                    CreateUserPoolClientRequest,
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
        return decode_response(response, UserPoolClientView)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        client_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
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
        client_name: str,
        *,
        redirect_uris: builtins.list[str],
        post_logout_redirect_uris: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolClientView:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
                },
                json_body=to_json_value(
                    UpdateUserPoolClientRequest(
                        post_logout_redirect_uris=post_logout_redirect_uris,
                        redirect_uris=redirect_uris,
                    ),
                    UpdateUserPoolClientRequest,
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
        return decode_response(response, UserPoolClientView)

    async def list_credentials(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        client_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolClientCredentials:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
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
        return decode_response(response, UserPoolClientCredentials)

    async def rotate_secret(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        client_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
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


class AsyncUserPoolsClientsWithRawResponse:
    """The methods of :class:`AsyncUserPoolsClients`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUserPoolsClients) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.list_credentials = async_to_raw_response_wrapper(resource.list_credentials)
        self.rotate_secret = async_to_raw_response_wrapper(resource.rotate_secret)


class UserPoolsClients(ApiBaseSync):
    """User pools clients API."""

    @property
    def with_raw_response(self) -> UserPoolsClientsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UserPoolsClientsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[UserPoolClientView]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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
        return decode_response(response, list[UserPoolClientView])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        kind: UserPoolClientKind | UserPoolClientKindLiteral,
        name: str,
        native: bool | None | Unset = UNSET,
        post_logout_redirect_uris: builtins.list[str] | None = None,
        redirect_uris: builtins.list[str] | None = None,
        scopes: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolClientView:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients",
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
                    CreateUserPoolClientRequest(
                        kind=kind,
                        name=name,
                        native=native,
                        post_logout_redirect_uris=post_logout_redirect_uris,
                        redirect_uris=redirect_uris,
                        scopes=scopes,
                    ),
                    CreateUserPoolClientRequest,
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
        return decode_response(response, UserPoolClientView)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        client_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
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
        client_name: str,
        *,
        redirect_uris: builtins.list[str],
        post_logout_redirect_uris: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolClientView:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
                },
                json_body=to_json_value(
                    UpdateUserPoolClientRequest(
                        post_logout_redirect_uris=post_logout_redirect_uris,
                        redirect_uris=redirect_uris,
                    ),
                    UpdateUserPoolClientRequest,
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
        return decode_response(response, UserPoolClientView)

    def list_credentials(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        client_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolClientCredentials:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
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
        return decode_response(response, UserPoolClientCredentials)

    def rotate_secret(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        client_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                    "client_name": client_name,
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


class UserPoolsClientsWithRawResponse:
    """The methods of :class:`UserPoolsClients`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UserPoolsClients) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.list_credentials = to_raw_response_wrapper(resource.list_credentials)
        self.rotate_secret = to_raw_response_wrapper(resource.rotate_secret)
