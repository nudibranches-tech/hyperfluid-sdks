# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .backup_placement import BackupPlacement, BackupPlacementLiteral
    from .backup_policy import BackupPolicy, BackupPolicyLiteral
    from .configuration_model import ConfigurationModel, ConfigurationModelLiteral
    from .engine import Engine, EngineLiteral
    from .node_tier import NodeTier, NodeTierLiteral
    from .pitr_request import PitrRequest, PitrRequestParam
    from .restore_from_backup import RestoreFromBackup, RestoreFromBackupParam


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlCrdRequestBody` object."""

    database_name: str
    """Name of the application database to create inside the PostgreSQL cluster.
    Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    backup_placement: BackupPlacement | BackupPlacementLiteral | None | Unset = UNSET

    backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET

    backup_target_id: UUID | None | Unset = UNSET
    """BackupTarget to use for on-demand and scheduled backups. Required when
    `backup_policy` is `automated`. Optional for `manual`, where it enables
    on-demand backups (target only, no schedule)."""

    configuration: ConfigurationModel | ConfigurationModelLiteral | None = None

    description: str | None | Unset = UNSET
    """Optional description for this database instance"""

    engine: Engine | EngineLiteral | None | Unset = UNSET

    expose_to_internet: bool | None = None
    """When true, the operator creates an external NodePort Service and publishes
    the endpoint. Defaults to false — clusters are private (in-cluster only)
    unless explicitly opted in."""

    extensions: list[str] | None = None
    """Extensions to enable from the platform catalog, by name. Each must be
    offered for the database's `engine`, which follows them when absent
    (PostGIS extensions need the `postgis` engine). Absent or empty enables none."""

    node_tier: NodeTier | NodeTierLiteral | None = None

    pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET

    placement_group: str | None | Unset = UNSET
    """The placement group to run in (ADR-0070), `shared-pool` included: id
    from `GET .../placement-groups?product=ManagedPostgreSQL`. Absent takes
    the defaults, resolved by the platform when the database is created and
    never written into it. The instances and the connection pooler run
    there; import and backup jobs run where the scheduler puts them. A
    group that does not exist or that the organization may not use is
    refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a data volume that would
    land on storage not serving the group with 422 `STORAGE_NOT_SERVING`."""

    port_forward: bool | None | Unset = UNSET
    """ADR-0062: lets principals holding `managed_postgresql:port_forward` on
    this database open `hfctl port-forward` tunnels to its PostgreSQL port.
    Absent is off, and the field stays absent in the resource: it is never
    defaulted. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
    platform administrator keeps the `managed_postgresql_port_forward`
    security rule off."""

    restore: RestoreFromBackup | RestoreFromBackupParam | None | Unset = UNSET

    storage_capacity: int | None = None
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None = None
    """User-defined tags"""

    version: str | None = None
    """PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life."""

    volume_backend: str | None | Unset = UNSET
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends?product=ManagedPostgreSQL`)
    to place the database volume on, WAL included. Absent, the platform
    resolves the default (environment, organization, then platform) when
    the database is reconciled, and nothing is stored in the resource; a
    restore does not inherit the source's backend. `403` when the backend
    is not granted to the environment, `422` when it is not ready."""


class _CreateManagedPostgresqlCrdRequestBodyParamRequired(t.TypedDict):
    database_name: str
    """Name of the application database to create inside the PostgreSQL cluster.
    Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""


class CreateManagedPostgresqlCrdRequestBodyParam(
    _CreateManagedPostgresqlCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateManagedPostgresqlCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    backup_placement: BackupPlacement | BackupPlacementLiteral | None

    backup_policy: BackupPolicy | BackupPolicyLiteral | None

    backup_target_id: UUID | None
    """BackupTarget to use for on-demand and scheduled backups. Required when
    `backup_policy` is `automated`. Optional for `manual`, where it enables
    on-demand backups (target only, no schedule)."""

    configuration: ConfigurationModel | ConfigurationModelLiteral

    description: str | None
    """Optional description for this database instance"""

    engine: Engine | EngineLiteral | None

    expose_to_internet: bool
    """When true, the operator creates an external NodePort Service and publishes
    the endpoint. Defaults to false — clusters are private (in-cluster only)
    unless explicitly opted in."""

    extensions: list[str]
    """Extensions to enable from the platform catalog, by name. Each must be
    offered for the database's `engine`, which follows them when absent
    (PostGIS extensions need the `postgis` engine). Absent or empty enables none."""

    node_tier: NodeTier | NodeTierLiteral

    pitr: PitrRequest | PitrRequestParam | None

    placement_group: str | None
    """The placement group to run in (ADR-0070), `shared-pool` included: id
    from `GET .../placement-groups?product=ManagedPostgreSQL`. Absent takes
    the defaults, resolved by the platform when the database is created and
    never written into it. The instances and the connection pooler run
    there; import and backup jobs run where the scheduler puts them. A
    group that does not exist or that the organization may not use is
    refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a data volume that would
    land on storage not serving the group with 422 `STORAGE_NOT_SERVING`."""

    port_forward: bool | None
    """ADR-0062: lets principals holding `managed_postgresql:port_forward` on
    this database open `hfctl port-forward` tunnels to its PostgreSQL port.
    Absent is off, and the field stays absent in the resource: it is never
    defaulted. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
    platform administrator keeps the `managed_postgresql_port_forward`
    security rule off."""

    restore: RestoreFromBackup | RestoreFromBackupParam | None

    storage_capacity: int
    """Storage capacity in GB (1-30)"""

    tags: list[str]
    """User-defined tags"""

    version: str
    """PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life."""

    volume_backend: str | None
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends?product=ManagedPostgreSQL`)
    to place the database volume on, WAL included. Absent, the platform
    resolves the default (environment, organization, then platform) when
    the database is reconciled, and nothing is stored in the resource; a
    restore does not inherit the source's backend. `403` when the backend
    is not granted to the environment, `422` when it is not ready."""
