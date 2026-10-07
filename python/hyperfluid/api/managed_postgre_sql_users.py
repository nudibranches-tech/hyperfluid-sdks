# this file is @generated
"""Managed postgre sql users API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateManagedPostgresqlUserCrdRequestBody,
    ManagedPostgresqlUserCrdSpecResponse,
    ManagedPostgresqlUserResponse,
    PatchManagedPostgresqlUserCrdRequestBody,
    PermissionLevel,
    PermissionLevelLiteral,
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


class AsyncManagedPostgreSqlUsers(ApiBaseAsync):
    """Managed postgre sql users API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgreSqlUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqlUsersWithRawResponse(self)

    async def list_organization_managed_postgresql_users(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ManagedPostgresqlUserResponse]:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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
        return decode_response(response, list[ManagedPostgresqlUserResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        *,
        username: str,
        description: str | None | Unset = UNSET,
        permission_level: PermissionLevel | PermissionLevelLiteral | None = None,
        tags: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlUserResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd`.

        :param description: Optional description (DB-only).
        :param tags: User-defined tags (DB-only).
        :param username: Postgres role name. Lowercase letters, digits and underscores; must start with a letter or underscore. The CRD `metadata.name` is derived by replacing `_` with `-`, so the same identifier shows up in the UI, the Postgres cluster, and Kubernetes."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlUserCrdRequestBody(
                        description=description,
                        permission_level=t.cast(
                            "PermissionLevel | None", permission_level
                        ),
                        tags=tags,
                        username=username,
                    ),
                    CreateManagedPostgresqlUserCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlUserResponse)

    async def retrieve_organization_managed_postgresql_user(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlUserResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlUserResponse)

    async def retrieve_organization_managed_postgresql_user_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlUserCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlUserCrdSpecResponse)

    async def delete_organization_managed_postgresql_user_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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

    async def update_organization_managed_postgresql_user_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        permission_level: PermissionLevel
        | PermissionLevelLiteral
        | None
        | Unset = UNSET,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`.

        :param description: Optional description (DB-only).
        :param tags: User-defined tags (DB-only)."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchManagedPostgresqlUserCrdRequestBody(
                        description=description,
                        permission_level=t.cast(
                            "PermissionLevel | None | Unset", permission_level
                        ),
                        tags=tags,
                    ),
                    PatchManagedPostgresqlUserCrdRequestBody,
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


class AsyncManagedPostgreSqlUsersWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqlUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqlUsers) -> None:
        self.list_organization_managed_postgresql_users = async_to_raw_response_wrapper(
            resource.list_organization_managed_postgresql_users
        )
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve_organization_managed_postgresql_user = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_managed_postgresql_user
            )
        )
        self.retrieve_organization_managed_postgresql_user_crd = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_managed_postgresql_user_crd
            )
        )
        self.delete_organization_managed_postgresql_user_crd = (
            async_to_raw_response_wrapper(
                resource.delete_organization_managed_postgresql_user_crd
            )
        )
        self.update_organization_managed_postgresql_user_crd = (
            async_to_raw_response_wrapper(
                resource.update_organization_managed_postgresql_user_crd
            )
        )


class ManagedPostgreSqlUsers(ApiBaseSync):
    """Managed postgre sql users API."""

    @property
    def with_raw_response(self) -> ManagedPostgreSqlUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqlUsersWithRawResponse(self)

    def list_organization_managed_postgresql_users(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ManagedPostgresqlUserResponse]:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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
        return decode_response(response, list[ManagedPostgresqlUserResponse])

    def create_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        *,
        username: str,
        description: str | None | Unset = UNSET,
        permission_level: PermissionLevel | PermissionLevelLiteral | None = None,
        tags: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlUserResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd`.

        :param description: Optional description (DB-only).
        :param tags: User-defined tags (DB-only).
        :param username: Postgres role name. Lowercase letters, digits and underscores; must start with a letter or underscore. The CRD `metadata.name` is derived by replacing `_` with `-`, so the same identifier shows up in the UI, the Postgres cluster, and Kubernetes."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlUserCrdRequestBody(
                        description=description,
                        permission_level=t.cast(
                            "PermissionLevel | None", permission_level
                        ),
                        tags=tags,
                        username=username,
                    ),
                    CreateManagedPostgresqlUserCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlUserResponse)

    def retrieve_organization_managed_postgresql_user(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlUserResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlUserResponse)

    def retrieve_organization_managed_postgresql_user_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlUserCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlUserCrdSpecResponse)

    def delete_organization_managed_postgresql_user_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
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

    def update_organization_managed_postgresql_user_crd(
        self,
        organization_id: UUID,
        cluster_id: UUID,
        user_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        permission_level: PermissionLevel
        | PermissionLevelLiteral
        | None
        | Unset = UNSET,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`.

        :param description: Optional description (DB-only).
        :param tags: User-defined tags (DB-only)."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cluster_id": encode_path_param(
                        "cluster_id", cluster_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchManagedPostgresqlUserCrdRequestBody(
                        description=description,
                        permission_level=t.cast(
                            "PermissionLevel | None | Unset", permission_level
                        ),
                        tags=tags,
                    ),
                    PatchManagedPostgresqlUserCrdRequestBody,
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


class ManagedPostgreSqlUsersWithRawResponse:
    """The methods of :class:`ManagedPostgreSqlUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqlUsers) -> None:
        self.list_organization_managed_postgresql_users = to_raw_response_wrapper(
            resource.list_organization_managed_postgresql_users
        )
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve_organization_managed_postgresql_user = to_raw_response_wrapper(
            resource.retrieve_organization_managed_postgresql_user
        )
        self.retrieve_organization_managed_postgresql_user_crd = (
            to_raw_response_wrapper(
                resource.retrieve_organization_managed_postgresql_user_crd
            )
        )
        self.delete_organization_managed_postgresql_user_crd = to_raw_response_wrapper(
            resource.delete_organization_managed_postgresql_user_crd
        )
        self.update_organization_managed_postgresql_user_crd = to_raw_response_wrapper(
            resource.update_organization_managed_postgresql_user_crd
        )
