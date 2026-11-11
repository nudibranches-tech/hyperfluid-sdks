# this file is @generated
"""Managed postgre sq ls managed postgresqls API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BackupPlacement,
    BackupPlacementLiteral,
    BackupPolicy,
    BackupPolicyLiteral,
    ConfigurationModel,
    ConfigurationModelLiteral,
    ManagedPostgresqlCrdSpecResponse,
    ManagedPostgresqlResponse,
    NodeTier,
    NodeTierLiteral,
    PatchManagedPostgresqlCrdRequestBody,
    PitrRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)
from .managed_postgre_sq_ls_managed_postgresqls_extensions import (
    AsyncManagedPostgreSqLsManagedPostgresqlsExtensions,
    AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse,
    ManagedPostgreSqLsManagedPostgresqlsExtensions,
    ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        PitrRequestParam,
    )


class AsyncManagedPostgreSqLsManagedPostgresqls(ApiBaseAsync):
    """Managed postgre sq ls managed postgresqls API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse(self)

    @functools.cached_property
    def extensions(self) -> AsyncManagedPostgreSqLsManagedPostgresqlsExtensions:
        """The extensions API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsExtensions(
            self._cfg, self._httpx_client
        )

    async def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlCrdSpecResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        instance_id: UUID,
        *,
        backup_placement: BackupPlacement
        | BackupPlacementLiteral
        | None
        | Unset = UNSET,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel
        | ConfigurationModelLiteral
        | None
        | Unset = UNSET,
        description: str | None | Unset = UNSET,
        expose_to_internet: bool | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET,
        pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET,
        storage_capacity: int | None | Unset = UNSET,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.

        :param backup_target_id: Attach a backup target (by id) to a database that has none yet, which enables its backups. Refused with 409 once it archives somewhere: moving it would strand its backups on the old target. Re-sending the current target is a no-op. `None` leaves the current target unchanged.
        :param description: Optional description (DB-only, not stored in CRD)
        :param expose_to_internet: When false, no external NodePort Service is created and no public endpoint is published. Flippable after creation.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags (DB-only, not stored in CRD)"""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchManagedPostgresqlCrdRequestBody(
                        backup_placement=backup_placement,
                        backup_policy=backup_policy,
                        backup_target_id=backup_target_id,
                        configuration=configuration,
                        description=description,
                        expose_to_internet=expose_to_internet,
                        node_tier=node_tier,
                        pitr=pitr,
                        storage_capacity=storage_capacity,
                        tags=tags,
                    ),
                    PatchManagedPostgresqlCrdRequestBody,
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

    async def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        follow: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`.

        :param tail_lines: Number of recent log lines to include before streaming live output. Defaults to 100.
        :param follow: Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "follow": follow,
                    },
                ),
                stream=True,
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
        return AsyncEventStream(response)


class AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLsManagedPostgresqls`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqLsManagedPostgresqls) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)

    @property
    def extensions(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
        """The extensions API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse(
            self._resource.extensions
        )


class ManagedPostgreSqLsManagedPostgresqls(ApiBaseSync):
    """Managed postgre sq ls managed postgresqls API."""

    @property
    def with_raw_response(self) -> ManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsManagedPostgresqlsWithRawResponse(self)

    @functools.cached_property
    def extensions(self) -> ManagedPostgreSqLsManagedPostgresqlsExtensions:
        """The extensions API."""
        return ManagedPostgreSqLsManagedPostgresqlsExtensions(
            self._cfg, self._httpx_client
        )

    def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlCrdSpecResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        instance_id: UUID,
        *,
        backup_placement: BackupPlacement
        | BackupPlacementLiteral
        | None
        | Unset = UNSET,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel
        | ConfigurationModelLiteral
        | None
        | Unset = UNSET,
        description: str | None | Unset = UNSET,
        expose_to_internet: bool | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET,
        pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET,
        storage_capacity: int | None | Unset = UNSET,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.

        :param backup_target_id: Attach a backup target (by id) to a database that has none yet, which enables its backups. Refused with 409 once it archives somewhere: moving it would strand its backups on the old target. Re-sending the current target is a no-op. `None` leaves the current target unchanged.
        :param description: Optional description (DB-only, not stored in CRD)
        :param expose_to_internet: When false, no external NodePort Service is created and no public endpoint is published. Flippable after creation.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags (DB-only, not stored in CRD)"""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchManagedPostgresqlCrdRequestBody(
                        backup_placement=backup_placement,
                        backup_policy=backup_policy,
                        backup_target_id=backup_target_id,
                        configuration=configuration,
                        description=description,
                        expose_to_internet=expose_to_internet,
                        node_tier=node_tier,
                        pitr=pitr,
                        storage_capacity=storage_capacity,
                        tags=tags,
                    ),
                    PatchManagedPostgresqlCrdRequestBody,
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

    def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        follow: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`.

        :param tail_lines: Number of recent log lines to include before streaming live output. Defaults to 100.
        :param follow: Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "follow": follow,
                    },
                ),
                stream=True,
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
        return EventStream(response)


class ManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLsManagedPostgresqls`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLsManagedPostgresqls) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)

    @property
    def extensions(
        self,
    ) -> ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
        """The extensions API."""
        return ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse(
            self._resource.extensions
        )
