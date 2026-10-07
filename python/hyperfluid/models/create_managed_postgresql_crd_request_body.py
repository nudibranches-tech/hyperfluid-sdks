# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .backup_policy import BackupPolicy
    from .configuration_model import ConfigurationModel
    from .engine import Engine
    from .node_tier import NodeTier
    from .pitr_request import PitrRequest
    from .restore_from_backup import RestoreFromBackup


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlCrdRequestBody` object."""

    database_name: str
    """Name of the application database to create inside the PostgreSQL cluster.
    Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    backup_policy: BackupPolicy | None = None

    backup_target_id: UUID | None | Unset = UNSET
    """BackupTarget to use for on-demand and scheduled backups. Required when
    `backup_policy` is `automated`. Optional for `manual`, where it enables
    on-demand backups (target only, no schedule)."""

    configuration: ConfigurationModel | None = None

    description: str | None | Unset = UNSET
    """Optional description for this database instance"""

    engine: Engine | None = None

    expose_to_internet: bool | None = None
    """When true, the operator creates an external NodePort Service and publishes
    the endpoint. Defaults to false — clusters are private (in-cluster only)
    unless explicitly opted in."""

    node_tier: NodeTier | None = None

    pitr: PitrRequest | None | Unset = UNSET

    restore: RestoreFromBackup | None | Unset = UNSET

    storage_capacity: int | None = None
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None = None
    """User-defined tags"""

    version: str | None = None
    """PostgreSQL major version (e.g. "17")"""
