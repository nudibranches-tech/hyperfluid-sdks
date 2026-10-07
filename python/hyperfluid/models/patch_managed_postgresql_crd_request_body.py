# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .backup_policy import BackupPolicy
    from .configuration_model import ConfigurationModel
    from .node_tier import NodeTier
    from .pitr_request import PitrRequest


@dataclasses.dataclass(kw_only=True)
class PatchManagedPostgresqlCrdRequestBody(BaseModel):
    """The `PatchManagedPostgresqlCrdRequestBody` object."""

    backup_policy: BackupPolicy | None | Unset = UNSET

    backup_target_id: UUID | None | Unset = UNSET
    """Attach or change the backup target (by id). Enables on-demand backups on a
    previously target-less database. `None` leaves the current target unchanged."""

    configuration: ConfigurationModel | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)"""

    expose_to_internet: bool | None | Unset = UNSET
    """When false, no external NodePort Service is created and no public endpoint
    is published. Flippable after creation."""

    node_tier: NodeTier | None | Unset = UNSET

    pitr: PitrRequest | None | Unset = UNSET

    storage_capacity: int | None | Unset = UNSET
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in CRD)"""
