# this file is @generated
"""Volume backups API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateVolumeBackupRequest,
    CreateVolumeRestoreRequest,
    ForgeAlignmentResponse,
    VolumeBackupCoverageResponse,
    VolumeBackupResponse,
    VolumeBackupSourceKind,
    VolumeBackupSourceKindLiteral,
    VolumeRestoreMode,
    VolumeRestoreModeLiteral,
    VolumeRestoreResponse,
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


class AsyncVolumeBackups(ApiBaseAsync):
    """Volume backups API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVolumeBackupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVolumeBackupsWithRawResponse(self)

    async def retrieve_organization_harbor_volume_backup_alignment(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        consumer_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgeAlignmentResponse:
        """Which of the source control forge's restore points its database can come back to: the
        database's archive window, the points inside it and the newest of them, the one to propose.

        :param consumer_name: The forge's app."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-alignment",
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
                        "consumer_name": consumer_name,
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
        return decode_response(response, ForgeAlignmentResponse)

    async def list_organization_harbor_volume_backup_coverage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        source_kind: VolumeBackupSourceKind
        | VolumeBackupSourceKindLiteral
        | None = None,
        source_name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VolumeBackupCoverageResponse]:
        """The backup state of the environment's live volumes: coverage, last success, next run and
        point count. Filter by app or workstation for its Backups tab."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-coverage",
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
                        "source_kind": source_kind,
                        "source_name": source_name,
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
        return decode_response(response, list[VolumeBackupCoverageResponse])

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        source_kind: VolumeBackupSourceKind
        | VolumeBackupSourceKindLiteral
        | None = None,
        source_name: str | None = None,
        claim_name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VolumeBackupResponse]:
        """The environment's restore points, newest first, deleted apps' and workstations' included.

        History groups by volume name: a volume deleted and re-created under the same name keeps its
        earlier points. Another user's workstation points appear only to a caller holding
        `volume_backup:manage_workspaces`, and that read is audited."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups",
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
                        "source_kind": source_kind,
                        "source_name": source_name,
                        "claim_name": claim_name,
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
        return decode_response(response, list[VolumeBackupResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        claim_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeBackupResponse:
        """Back up a volume now. `202`: the operator takes the point; poll it until it is no longer
        `in_flight`. `409` while a point of the volume is in flight or the volume is not backed up.
        A workstation's volume needs its owner, or `volume_backup:manage_workspaces` (audited).

        :param claim_name: The volume to back up now."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVolumeBackupRequest(
                        claim_name=claim_name,
                    ),
                    CreateVolumeBackupRequest,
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
        return decode_response(response, VolumeBackupResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeBackupResponse:
        """One restore point. Another user's workstation point is `403` without
        `volume_backup:manage_workspaces`; with it, the read is audited."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, VolumeBackupResponse)

    async def list_organization_harbor_volume_restores(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        consumer_kind: VolumeBackupSourceKind
        | VolumeBackupSourceKindLiteral
        | None = None,
        consumer_name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VolumeRestoreResponse]:
        """The environment's restores, newest first: running, finished and failed ones.

        A workstation's restore is the user's who asked; another user's appears only to a caller
        holding `volume_backup:manage_workspaces`, and that read is audited."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores",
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
                        "consumer_kind": consumer_kind,
                        "consumer_name": consumer_name,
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
        return decode_response(response, list[VolumeRestoreResponse])

    async def create_organization_harbor_volume_restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        backup_name: str,
        consumer_kind: VolumeBackupSourceKind | VolumeBackupSourceKindLiteral,
        consumer_name: str,
        mode: VolumeRestoreMode | VolumeRestoreModeLiteral,
        align_database: bool | None = None,
        safety_backup: bool | None | Unset = UNSET,
        volume_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeRestoreResponse:
        """Restores a restore point. `202`: the operator does the work; poll the restore until it is
        no longer `in_flight`.

        `InPlace` replaces the volume of the stopped app the point was taken from (`409` while it
        runs). With `align_database`, the source control forge's volume and database come back to
        the point's time together; the restore stops and restarts the forge itself, and needs
        `app_instance:update` on its `AppInstance` (`409` when the database's archive does not reach
        the point, naming the newest point it reaches). `NewClaim` creates a new volume: a new persistence entry of an app (`volume_name`), a
        new app, or a new workstation. It also needs `container_app:update` on an existing app, and
        the create permission of a new app or workstation. A workstation's point is its owner's, or
        `volume_backup:manage_workspaces`' (audited). An app's point restored into another app also
        needs `container_app:update` on the source app, and the points of the source control forge
        and of template-installed apps only go back to their own app. `409` for a point that is not complete, a
        volume another restore still holds, or a volume name already in use; `429` past the
        environment's daily limit of restores.

        :param align_database: The platform forge only, `InPlace`: its database comes back to the point's time with the volume. The forge is stopped by the restore and started again after it.
        :param backup_name: The restore point to bring back.
        :param consumer_name: The app or workstation. `InPlace`: the app the point was taken from.
        :param safety_backup: `InPlace` only: `false` skips the point taken before the volume is replaced. Omitted, it is taken.
        :param volume_name: An app's `NewClaim`: the name of the new persistence entry, whose volume is `<app>-<volume_name>`. Ignored otherwise."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVolumeRestoreRequest(
                        align_database=align_database,
                        backup_name=backup_name,
                        consumer_kind=consumer_kind,
                        consumer_name=consumer_name,
                        mode=mode,
                        safety_backup=safety_backup,
                        volume_name=volume_name,
                    ),
                    CreateVolumeRestoreRequest,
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
        return decode_response(response, VolumeRestoreResponse)

    async def retrieve_organization_harbor_volume_restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeRestoreResponse:
        """One restore. Another user's workstation restore is `403` without
        `volume_backup:manage_workspaces`; with it, the read is audited."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, VolumeRestoreResponse)

    async def delete_organization_harbor_volume_restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Releases the hold of a failed restore: "start with an empty volume". Only a restore that
        failed after the old volume was deleted, and kept the volume held, can be released (`409`
        otherwise); the operator then lets the app create the volume empty. The release is audited."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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


class AsyncVolumeBackupsWithRawResponse:
    """The methods of :class:`AsyncVolumeBackups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVolumeBackups) -> None:
        self.retrieve_organization_harbor_volume_backup_alignment = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_volume_backup_alignment
            )
        )
        self.list_organization_harbor_volume_backup_coverage = (
            async_to_raw_response_wrapper(
                resource.list_organization_harbor_volume_backup_coverage
            )
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_organization_harbor_volume_restores = async_to_raw_response_wrapper(
            resource.list_organization_harbor_volume_restores
        )
        self.create_organization_harbor_volume_restore = async_to_raw_response_wrapper(
            resource.create_organization_harbor_volume_restore
        )
        self.retrieve_organization_harbor_volume_restore = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_volume_restore
            )
        )
        self.delete_organization_harbor_volume_restore = async_to_raw_response_wrapper(
            resource.delete_organization_harbor_volume_restore
        )


class VolumeBackups(ApiBaseSync):
    """Volume backups API."""

    @property
    def with_raw_response(self) -> VolumeBackupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VolumeBackupsWithRawResponse(self)

    def retrieve_organization_harbor_volume_backup_alignment(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        consumer_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgeAlignmentResponse:
        """Which of the source control forge's restore points its database can come back to: the
        database's archive window, the points inside it and the newest of them, the one to propose.

        :param consumer_name: The forge's app."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-alignment",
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
                        "consumer_name": consumer_name,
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
        return decode_response(response, ForgeAlignmentResponse)

    def list_organization_harbor_volume_backup_coverage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        source_kind: VolumeBackupSourceKind
        | VolumeBackupSourceKindLiteral
        | None = None,
        source_name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VolumeBackupCoverageResponse]:
        """The backup state of the environment's live volumes: coverage, last success, next run and
        point count. Filter by app or workstation for its Backups tab."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-coverage",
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
                        "source_kind": source_kind,
                        "source_name": source_name,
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
        return decode_response(response, list[VolumeBackupCoverageResponse])

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        source_kind: VolumeBackupSourceKind
        | VolumeBackupSourceKindLiteral
        | None = None,
        source_name: str | None = None,
        claim_name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VolumeBackupResponse]:
        """The environment's restore points, newest first, deleted apps' and workstations' included.

        History groups by volume name: a volume deleted and re-created under the same name keeps its
        earlier points. Another user's workstation points appear only to a caller holding
        `volume_backup:manage_workspaces`, and that read is audited."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups",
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
                        "source_kind": source_kind,
                        "source_name": source_name,
                        "claim_name": claim_name,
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
        return decode_response(response, list[VolumeBackupResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        claim_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeBackupResponse:
        """Back up a volume now. `202`: the operator takes the point; poll it until it is no longer
        `in_flight`. `409` while a point of the volume is in flight or the volume is not backed up.
        A workstation's volume needs its owner, or `volume_backup:manage_workspaces` (audited).

        :param claim_name: The volume to back up now."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVolumeBackupRequest(
                        claim_name=claim_name,
                    ),
                    CreateVolumeBackupRequest,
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
        return decode_response(response, VolumeBackupResponse)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeBackupResponse:
        """One restore point. Another user's workstation point is `403` without
        `volume_backup:manage_workspaces`; with it, the read is audited."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, VolumeBackupResponse)

    def list_organization_harbor_volume_restores(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        consumer_kind: VolumeBackupSourceKind
        | VolumeBackupSourceKindLiteral
        | None = None,
        consumer_name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VolumeRestoreResponse]:
        """The environment's restores, newest first: running, finished and failed ones.

        A workstation's restore is the user's who asked; another user's appears only to a caller
        holding `volume_backup:manage_workspaces`, and that read is audited."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores",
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
                        "consumer_kind": consumer_kind,
                        "consumer_name": consumer_name,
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
        return decode_response(response, list[VolumeRestoreResponse])

    def create_organization_harbor_volume_restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        backup_name: str,
        consumer_kind: VolumeBackupSourceKind | VolumeBackupSourceKindLiteral,
        consumer_name: str,
        mode: VolumeRestoreMode | VolumeRestoreModeLiteral,
        align_database: bool | None = None,
        safety_backup: bool | None | Unset = UNSET,
        volume_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeRestoreResponse:
        """Restores a restore point. `202`: the operator does the work; poll the restore until it is
        no longer `in_flight`.

        `InPlace` replaces the volume of the stopped app the point was taken from (`409` while it
        runs). With `align_database`, the source control forge's volume and database come back to
        the point's time together; the restore stops and restarts the forge itself, and needs
        `app_instance:update` on its `AppInstance` (`409` when the database's archive does not reach
        the point, naming the newest point it reaches). `NewClaim` creates a new volume: a new persistence entry of an app (`volume_name`), a
        new app, or a new workstation. It also needs `container_app:update` on an existing app, and
        the create permission of a new app or workstation. A workstation's point is its owner's, or
        `volume_backup:manage_workspaces`' (audited). An app's point restored into another app also
        needs `container_app:update` on the source app, and the points of the source control forge
        and of template-installed apps only go back to their own app. `409` for a point that is not complete, a
        volume another restore still holds, or a volume name already in use; `429` past the
        environment's daily limit of restores.

        :param align_database: The platform forge only, `InPlace`: its database comes back to the point's time with the volume. The forge is stopped by the restore and started again after it.
        :param backup_name: The restore point to bring back.
        :param consumer_name: The app or workstation. `InPlace`: the app the point was taken from.
        :param safety_backup: `InPlace` only: `false` skips the point taken before the volume is replaced. Omitted, it is taken.
        :param volume_name: An app's `NewClaim`: the name of the new persistence entry, whose volume is `<app>-<volume_name>`. Ignored otherwise."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateVolumeRestoreRequest(
                        align_database=align_database,
                        backup_name=backup_name,
                        consumer_kind=consumer_kind,
                        consumer_name=consumer_name,
                        mode=mode,
                        safety_backup=safety_backup,
                        volume_name=volume_name,
                    ),
                    CreateVolumeRestoreRequest,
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
        return decode_response(response, VolumeRestoreResponse)

    def retrieve_organization_harbor_volume_restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeRestoreResponse:
        """One restore. Another user's workstation restore is `403` without
        `volume_backup:manage_workspaces`; with it, the read is audited."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, VolumeRestoreResponse)

    def delete_organization_harbor_volume_restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Releases the hold of a failed restore: "start with an empty volume". Only a restore that
        failed after the old volume was deleted, and kept the volume held, can be released (`409`
        otherwise); the operator then lets the app create the volume empty. The release is audited."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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


class VolumeBackupsWithRawResponse:
    """The methods of :class:`VolumeBackups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VolumeBackups) -> None:
        self.retrieve_organization_harbor_volume_backup_alignment = (
            to_raw_response_wrapper(
                resource.retrieve_organization_harbor_volume_backup_alignment
            )
        )
        self.list_organization_harbor_volume_backup_coverage = to_raw_response_wrapper(
            resource.list_organization_harbor_volume_backup_coverage
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_organization_harbor_volume_restores = to_raw_response_wrapper(
            resource.list_organization_harbor_volume_restores
        )
        self.create_organization_harbor_volume_restore = to_raw_response_wrapper(
            resource.create_organization_harbor_volume_restore
        )
        self.retrieve_organization_harbor_volume_restore = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_volume_restore
        )
        self.delete_organization_harbor_volume_restore = to_raw_response_wrapper(
            resource.delete_organization_harbor_volume_restore
        )
