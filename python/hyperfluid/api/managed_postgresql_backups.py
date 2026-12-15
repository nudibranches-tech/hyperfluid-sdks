# this file is @generated
"""Managed postgresql backups API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BackupTargetInstance,
    BackupTargetInstanceLiteral,
    CreateManagedPostgresqlBackupCrdRequestBody,
    ManagedPostgresqlBackupCrdResponse,
    ManagedPostgresqlBackupResponse,
    ManagedPostgresqlBackupSort,
    ManagedPostgresqlBackupSortLiteral,
    ManagedPostgresqlBackupsPage,
    SortDir,
    SortDirLiteral,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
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


class AsyncManagedPostgresqlBackups(ApiBaseAsync):
    """Managed postgresql backups API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgresqlBackupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgresqlBackupsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        backup_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_id": encode_path_param(
                        "backup_id", backup_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlBackupResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        backup_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_id": encode_path_param(
                        "backup_id", backup_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlBackupCrdResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        backup_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_id": encode_path_param(
                        "backup_id", backup_id, "simple", False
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

    def list_organization_managed_postgresql_backups(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        sort: ManagedPostgresqlBackupSort
        | ManagedPostgresqlBackupSortLiteral
        | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        ManagedPostgresqlBackupResponse,
        AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
    ]:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups`: the first page, iterate it for every item.

        :param page: Zero-based page index.
        :param limit: Page size (max 50).
        :param sort: Column to order by. Absent keeps the default, newest backup first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: int | None) -> ManagedPostgresqlBackupsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "managed_postgresql_id": encode_path_param(
                            "managed_postgresql_id",
                            managed_postgresql_id,
                            "simple",
                            False,
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, ManagedPostgresqlBackupsPage)

        paging = PagePaging[
            ManagedPostgresqlBackupsPage, ManagedPostgresqlBackupResponse
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage._first(
                fetch, page, paging
            )
        )

    async def create_crd(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        target: BackupTargetInstance | BackupTargetInstanceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlBackupCrdRequestBody(
                        target=target,
                    ),
                    CreateManagedPostgresqlBackupCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlBackupResponse)


class AsyncManagedPostgresqlBackupsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgresqlBackups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgresqlBackups) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.list_organization_managed_postgresql_backups = (
            async_to_raw_response_wrapper(
                resource.list_organization_managed_postgresql_backups
            )
        )
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)


class ManagedPostgresqlBackups(ApiBaseSync):
    """Managed postgresql backups API."""

    @property
    def with_raw_response(self) -> ManagedPostgresqlBackupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgresqlBackupsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        backup_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_id": encode_path_param(
                        "backup_id", backup_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlBackupResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        backup_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_id": encode_path_param(
                        "backup_id", backup_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlBackupCrdResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        backup_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_id": encode_path_param(
                        "backup_id", backup_id, "simple", False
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

    def list_organization_managed_postgresql_backups(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        sort: ManagedPostgresqlBackupSort
        | ManagedPostgresqlBackupSortLiteral
        | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups`: the first page, iterate it for every item.

        :param page: Zero-based page index.
        :param limit: Page size (max 50).
        :param sort: Column to order by. Absent keeps the default, newest backup first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: int | None) -> ManagedPostgresqlBackupsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "managed_postgresql_id": encode_path_param(
                            "managed_postgresql_id",
                            managed_postgresql_id,
                            "simple",
                            False,
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, ManagedPostgresqlBackupsPage)

        paging = PagePaging[
            ManagedPostgresqlBackupsPage, ManagedPostgresqlBackupResponse
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return (
            ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage._first(
                fetch, page, paging
            )
        )

    def create_crd(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        target: BackupTargetInstance | BackupTargetInstanceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlBackupResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlBackupCrdRequestBody(
                        target=target,
                    ),
                    CreateManagedPostgresqlBackupCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlBackupResponse)


class ManagedPostgresqlBackupsWithRawResponse:
    """The methods of :class:`ManagedPostgresqlBackups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgresqlBackups) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.list_organization_managed_postgresql_backups = to_raw_response_wrapper(
            resource.list_organization_managed_postgresql_backups
        )
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
