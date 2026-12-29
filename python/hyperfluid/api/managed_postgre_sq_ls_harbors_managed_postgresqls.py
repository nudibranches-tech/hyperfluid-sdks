# this file is @generated
"""Managed postgre sq ls harbors managed postgresqls API."""

from __future__ import annotations

import builtins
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
    CreateManagedPostgresqlCrdRequestBody,
    Engine,
    EngineLiteral,
    ManagedPostgresqlResponse,
    NodeTier,
    NodeTierLiteral,
    PitrRequest,
    RestoreFromBackup,
    WorkloadEgress,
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
        PitrRequestParam,
        RestoreFromBackupParam,
        WorkloadEgressParam,
    )


class AsyncManagedPostgreSqLsHarborsManagedPostgresqls(ApiBaseAsync):
    """Managed postgre sq ls harbors managed postgresqls API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse(self)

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
    ) -> builtins.list[ManagedPostgresqlResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls",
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
        return decode_response(response, list[ManagedPostgresqlResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        database_name: str,
        name: str,
        backup_placement: BackupPlacement
        | BackupPlacementLiteral
        | None
        | Unset = UNSET,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel | ConfigurationModelLiteral | None = None,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        engine: Engine | EngineLiteral | None | Unset = UNSET,
        expose_to_internet: bool | None = None,
        extensions: builtins.list[str] | None = None,
        node_tier: NodeTier | NodeTierLiteral | None = None,
        pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET,
        placement_group: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        restore: RestoreFromBackup | RestoreFromBackupParam | None | Unset = UNSET,
        storage_capacity: int | None = None,
        tags: builtins.list[str] | None = None,
        version: str | None = None,
        volume_backend: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd`.

        :param backup_target_id: BackupTarget to use for on-demand and scheduled backups. Required when `backup_policy` is `automated`. Optional for `manual`, where it enables on-demand backups (target only, no schedule).
        :param database_name: Name of the application database to create inside the PostgreSQL cluster. Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
        :param description: Optional description for this database instance
        :param expose_to_internet: When true, the instance gets an external endpoint, published in its status. Defaults to false — clusters are private (in-cluster only) unless explicitly opted in.
        :param extensions: Extensions to enable from the platform catalog, by name. Each must be offered for the database's `engine`, which follows them when absent (PostGIS extensions need the `postgis` engine). Absent or empty enables none.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param placement_group: The placement group to run in, `shared-pool` included: id from `GET .../placement-groups?product=ManagedPostgreSQL`. Absent takes the defaults, resolved by the platform when the database is created and never written into it. The instances and the connection pooler run there; import and backup jobs run where the scheduler puts them. A group that does not exist or that the organization may not use is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a data volume that would land on storage not serving the group with 422 `STORAGE_NOT_SERVING`.
        :param port_forward: Lets principals holding `managed_postgresql:port_forward` on this database open `hfctl port-forward` tunnels to its PostgreSQL port. Absent is off, and the field stays absent in the resource: it is never defaulted. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `managed_postgresql_port_forward` security rule off.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags
        :param version: PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=ManagedPostgreSQL`) to place the database volume on, WAL included. Absent, the platform applies the default of the environment, else of the organization, else its own. A restore does not take the source's backend. `403` when the backend is not granted to the environment, `422` when it is not ready."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlCrdRequestBody(
                        backup_placement=backup_placement,
                        backup_policy=backup_policy,
                        backup_target_id=backup_target_id,
                        configuration=configuration,
                        database_name=database_name,
                        description=description,
                        egress=egress,
                        engine=engine,
                        expose_to_internet=expose_to_internet,
                        extensions=extensions,
                        name=name,
                        node_tier=node_tier,
                        pitr=pitr,
                        placement_group=placement_group,
                        port_forward=port_forward,
                        restore=restore,
                        storage_capacity=storage_capacity,
                        tags=tags,
                        version=version,
                        volume_backend=volume_backend,
                    ),
                    CreateManagedPostgresqlCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlResponse)


class AsyncManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLsHarborsManagedPostgresqls`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: AsyncManagedPostgreSqLsHarborsManagedPostgresqls
    ) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)


class ManagedPostgreSqLsHarborsManagedPostgresqls(ApiBaseSync):
    """Managed postgre sq ls harbors managed postgresqls API."""

    @property
    def with_raw_response(
        self,
    ) -> ManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse(self)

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
    ) -> builtins.list[ManagedPostgresqlResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls",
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
        return decode_response(response, list[ManagedPostgresqlResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        database_name: str,
        name: str,
        backup_placement: BackupPlacement
        | BackupPlacementLiteral
        | None
        | Unset = UNSET,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel | ConfigurationModelLiteral | None = None,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        engine: Engine | EngineLiteral | None | Unset = UNSET,
        expose_to_internet: bool | None = None,
        extensions: builtins.list[str] | None = None,
        node_tier: NodeTier | NodeTierLiteral | None = None,
        pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET,
        placement_group: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        restore: RestoreFromBackup | RestoreFromBackupParam | None | Unset = UNSET,
        storage_capacity: int | None = None,
        tags: builtins.list[str] | None = None,
        version: str | None = None,
        volume_backend: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd`.

        :param backup_target_id: BackupTarget to use for on-demand and scheduled backups. Required when `backup_policy` is `automated`. Optional for `manual`, where it enables on-demand backups (target only, no schedule).
        :param database_name: Name of the application database to create inside the PostgreSQL cluster. Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
        :param description: Optional description for this database instance
        :param expose_to_internet: When true, the instance gets an external endpoint, published in its status. Defaults to false — clusters are private (in-cluster only) unless explicitly opted in.
        :param extensions: Extensions to enable from the platform catalog, by name. Each must be offered for the database's `engine`, which follows them when absent (PostGIS extensions need the `postgis` engine). Absent or empty enables none.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param placement_group: The placement group to run in, `shared-pool` included: id from `GET .../placement-groups?product=ManagedPostgreSQL`. Absent takes the defaults, resolved by the platform when the database is created and never written into it. The instances and the connection pooler run there; import and backup jobs run where the scheduler puts them. A group that does not exist or that the organization may not use is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a data volume that would land on storage not serving the group with 422 `STORAGE_NOT_SERVING`.
        :param port_forward: Lets principals holding `managed_postgresql:port_forward` on this database open `hfctl port-forward` tunnels to its PostgreSQL port. Absent is off, and the field stays absent in the resource: it is never defaulted. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `managed_postgresql_port_forward` security rule off.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags
        :param version: PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=ManagedPostgreSQL`) to place the database volume on, WAL included. Absent, the platform applies the default of the environment, else of the organization, else its own. A restore does not take the source's backend. `403` when the backend is not granted to the environment, `422` when it is not ready."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlCrdRequestBody(
                        backup_placement=backup_placement,
                        backup_policy=backup_policy,
                        backup_target_id=backup_target_id,
                        configuration=configuration,
                        database_name=database_name,
                        description=description,
                        egress=egress,
                        engine=engine,
                        expose_to_internet=expose_to_internet,
                        extensions=extensions,
                        name=name,
                        node_tier=node_tier,
                        pitr=pitr,
                        placement_group=placement_group,
                        port_forward=port_forward,
                        restore=restore,
                        storage_capacity=storage_capacity,
                        tags=tags,
                        version=version,
                        volume_backend=volume_backend,
                    ),
                    CreateManagedPostgresqlCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlResponse)


class ManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLsHarborsManagedPostgresqls`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLsHarborsManagedPostgresqls) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
