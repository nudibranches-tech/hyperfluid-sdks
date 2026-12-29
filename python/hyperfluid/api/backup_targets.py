# this file is @generated
"""Backup targets API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BackupTargetCrdSpecResponse,
    BackupTargetResponse,
    BackupTargetSourceRequest,
    BackupTargetVolumePointsResponse,
    CreateBackupTargetCrdRequestBody,
    PatchBackupTargetCrdRequestBody,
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
        BackupTargetSourceRequestParam,
    )


class AsyncBackupTargets(ApiBaseAsync):
    """Backup targets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBackupTargetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBackupTargetsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetResponse:
        """`GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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
        return decode_response(response, BackupTargetResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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
        return decode_response(response, BackupTargetCrdSpecResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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

    async def update_crd(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        access_key_secret_name: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        destination_path: str | None | Unset = UNSET,
        endpoint_url: str | None | Unset = UNSET,
        retention_days: int | None | Unset = UNSET,
        secret_access_key_secret_name: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`.

        :param retention_days: Days of backups and WAL archives to keep before expiring them, 1..=35."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchBackupTargetCrdRequestBody(
                        access_key_secret_name=access_key_secret_name,
                        description=description,
                        destination_path=destination_path,
                        endpoint_url=endpoint_url,
                        retention_days=retention_days,
                        secret_access_key_secret_name=secret_access_key_secret_name,
                        tags=tags,
                    ),
                    PatchBackupTargetCrdRequestBody,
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

    async def list_volume_points(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetVolumePointsResponse:
        """`GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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
        return decode_response(response, BackupTargetVolumePointsResponse)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[BackupTargetResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[BackupTargetResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        source: BackupTargetSourceRequest | BackupTargetSourceRequestParam,
        description: str | None | Unset = UNSET,
        insecure: bool | None = None,
        retention_days: int | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd`.

        :param description: Optional description
        :param insecure: Skip TLS certificate verification when probing the S3 endpoint. Intended for development (self-signed certs). Defaults to false. Ignored for `internal` source, which is reached through the bucket's own in-cluster storage gateway.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param retention_days: Days of backups and WAL archives to keep before expiring them, 1..=35. Omitted means the platform default (7 days).
        :param tags: User-defined tags"""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateBackupTargetCrdRequestBody(
                        description=description,
                        insecure=insecure,
                        name=name,
                        retention_days=retention_days,
                        source=source,
                        tags=tags,
                    ),
                    CreateBackupTargetCrdRequestBody,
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
        return decode_response(response, BackupTargetResponse)


class AsyncBackupTargetsWithRawResponse:
    """The methods of :class:`AsyncBackupTargets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBackupTargets) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.list_volume_points = async_to_raw_response_wrapper(
            resource.list_volume_points
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)


class BackupTargets(ApiBaseSync):
    """Backup targets API."""

    @property
    def with_raw_response(self) -> BackupTargetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BackupTargetsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetResponse:
        """`GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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
        return decode_response(response, BackupTargetResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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
        return decode_response(response, BackupTargetCrdSpecResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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

    def update_crd(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        access_key_secret_name: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        destination_path: str | None | Unset = UNSET,
        endpoint_url: str | None | Unset = UNSET,
        retention_days: int | None | Unset = UNSET,
        secret_access_key_secret_name: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`.

        :param retention_days: Days of backups and WAL archives to keep before expiring them, 1..=35."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchBackupTargetCrdRequestBody(
                        access_key_secret_name=access_key_secret_name,
                        description=description,
                        destination_path=destination_path,
                        endpoint_url=endpoint_url,
                        retention_days=retention_days,
                        secret_access_key_secret_name=secret_access_key_secret_name,
                        tags=tags,
                    ),
                    PatchBackupTargetCrdRequestBody,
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

    def list_volume_points(
        self,
        organization_id: UUID,
        backup_target_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetVolumePointsResponse:
        """`GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "backup_target_id": encode_path_param(
                        "backup_target_id", backup_target_id, "simple", False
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
        return decode_response(response, BackupTargetVolumePointsResponse)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[BackupTargetResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[BackupTargetResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        source: BackupTargetSourceRequest | BackupTargetSourceRequestParam,
        description: str | None | Unset = UNSET,
        insecure: bool | None = None,
        retention_days: int | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BackupTargetResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd`.

        :param description: Optional description
        :param insecure: Skip TLS certificate verification when probing the S3 endpoint. Intended for development (self-signed certs). Defaults to false. Ignored for `internal` source, which is reached through the bucket's own in-cluster storage gateway.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param retention_days: Days of backups and WAL archives to keep before expiring them, 1..=35. Omitted means the platform default (7 days).
        :param tags: User-defined tags"""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateBackupTargetCrdRequestBody(
                        description=description,
                        insecure=insecure,
                        name=name,
                        retention_days=retention_days,
                        source=source,
                        tags=tags,
                    ),
                    CreateBackupTargetCrdRequestBody,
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
        return decode_response(response, BackupTargetResponse)


class BackupTargetsWithRawResponse:
    """The methods of :class:`BackupTargets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: BackupTargets) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.list_volume_points = to_raw_response_wrapper(resource.list_volume_points)
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
