# this file is @generated
"""Managed postgre sq ls managed postgresqls crd API."""

from __future__ import annotations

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
    NodeTier,
    NodeTierLiteral,
    PatchManagedPostgresqlCrdRequestBody,
    PitrRequest,
    PlacementEditDto,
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
    from ..models import (
        PitrRequestParam,
        PlacementEditDtoParam,
    )


class AsyncManagedPostgreSqLsManagedPostgresqlsCrd(ApiBaseAsync):
    """Managed postgre sq ls managed postgresqls crd API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse(self)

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

    async def delete(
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

    async def update(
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
        placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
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
        :param port_forward: ADR-0062: `true` lets principals holding `managed_postgresql:port_forward` on this database open `hfctl port-forward` tunnels to its PostgreSQL port; `false` turns it off (written to the resource as `false`). `None` leaves it unchanged. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `managed_postgresql_port_forward` security rule off; `false` is always accepted.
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
                        placement=placement,
                        port_forward=port_forward,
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

    async def restart(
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
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd/restart`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd/restart",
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


class AsyncManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLsManagedPostgresqlsCrd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqLsManagedPostgresqlsCrd) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.restart = async_to_raw_response_wrapper(resource.restart)


class ManagedPostgreSqLsManagedPostgresqlsCrd(ApiBaseSync):
    """Managed postgre sq ls managed postgresqls crd API."""

    @property
    def with_raw_response(
        self,
    ) -> ManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse(self)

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

    def delete(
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

    def update(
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
        placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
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
        :param port_forward: ADR-0062: `true` lets principals holding `managed_postgresql:port_forward` on this database open `hfctl port-forward` tunnels to its PostgreSQL port; `false` turns it off (written to the resource as `false`). `None` leaves it unchanged. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `managed_postgresql_port_forward` security rule off; `false` is always accepted.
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
                        placement=placement,
                        port_forward=port_forward,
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

    def restart(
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
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd/restart`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd/restart",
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


class ManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLsManagedPostgresqlsCrd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLsManagedPostgresqlsCrd) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.restart = to_raw_response_wrapper(resource.restart)
