# this file is @generated
"""Handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AddUser,
    CreateUser,
    User,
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


class AsyncHandlers(ApiBaseAsync):
    """Handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHandlersWithRawResponse(self)

    async def delete_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/{data_container_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/{data_container_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    async def create_organization_user(
        self,
        organization_id: UUID,
        *,
        email: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> User:
        """`POST /api/v1/organizations/{organization_id}/users`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddUser(
                        email=email,
                    ),
                    AddUser,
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
        return decode_response(response, User)

    async def delete_organization_user(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/users/{user_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/users/{user_id}",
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

    async def create_user(
        self,
        *,
        email: str,
        first_name: str,
        last_name: str,
        oauth_id: UUID,
        organization_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> User:
        """`POST /api/v1/users`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/users",
                json_body=to_json_value(
                    CreateUser(
                        email=email,
                        first_name=first_name,
                        last_name=last_name,
                        oauth_id=oauth_id,
                        organization_id=organization_id,
                    ),
                    CreateUser,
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
        return decode_response(response, User)


class AsyncHandlersWithRawResponse:
    """The methods of :class:`AsyncHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHandlers) -> None:
        self.delete_data_container = async_to_raw_response_wrapper(
            resource.delete_data_container
        )
        self.create_organization_user = async_to_raw_response_wrapper(
            resource.create_organization_user
        )
        self.delete_organization_user = async_to_raw_response_wrapper(
            resource.delete_organization_user
        )
        self.create_user = async_to_raw_response_wrapper(resource.create_user)


class Handlers(ApiBaseSync):
    """Handlers API."""

    @property
    def with_raw_response(self) -> HandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HandlersWithRawResponse(self)

    def delete_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/{data_container_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/{data_container_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    def create_organization_user(
        self,
        organization_id: UUID,
        *,
        email: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> User:
        """`POST /api/v1/organizations/{organization_id}/users`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddUser(
                        email=email,
                    ),
                    AddUser,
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
        return decode_response(response, User)

    def delete_organization_user(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/users/{user_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/users/{user_id}",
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

    def create_user(
        self,
        *,
        email: str,
        first_name: str,
        last_name: str,
        oauth_id: UUID,
        organization_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> User:
        """`POST /api/v1/users`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/users",
                json_body=to_json_value(
                    CreateUser(
                        email=email,
                        first_name=first_name,
                        last_name=last_name,
                        oauth_id=oauth_id,
                        organization_id=organization_id,
                    ),
                    CreateUser,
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
        return decode_response(response, User)


class HandlersWithRawResponse:
    """The methods of :class:`Handlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Handlers) -> None:
        self.delete_data_container = to_raw_response_wrapper(
            resource.delete_data_container
        )
        self.create_organization_user = to_raw_response_wrapper(
            resource.create_organization_user
        )
        self.delete_organization_user = to_raw_response_wrapper(
            resource.delete_organization_user
        )
        self.create_user = to_raw_response_wrapper(resource.create_user)
