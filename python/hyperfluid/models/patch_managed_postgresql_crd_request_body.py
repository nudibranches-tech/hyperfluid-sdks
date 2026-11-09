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
    from .node_tier import NodeTier, NodeTierLiteral
    from .pitr_request import PitrRequest, PitrRequestParam


@dataclasses.dataclass(kw_only=True)
class PatchManagedPostgresqlCrdRequestBody(BaseModel):
    """The `PatchManagedPostgresqlCrdRequestBody` object."""

    backup_placement: BackupPlacement | BackupPlacementLiteral | None | Unset = UNSET

    backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET

    backup_target_id: UUID | None | Unset = UNSET
    """Attach a backup target (by id) to a database that has none yet, which
    enables its backups. Refused with 409 once it archives somewhere: moving
    it would strand its backups on the old target. Re-sending the current
    target is a no-op. `None` leaves the current target unchanged."""

    configuration: ConfigurationModel | ConfigurationModelLiteral | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)"""

    expose_to_internet: bool | None | Unset = UNSET
    """When false, no external NodePort Service is created and no public endpoint
    is published. Flippable after creation."""

    node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET

    pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET

    storage_capacity: int | None | Unset = UNSET
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in CRD)"""


class PatchManagedPostgresqlCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchManagedPostgresqlCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    backup_placement: BackupPlacement | BackupPlacementLiteral | None

    backup_policy: BackupPolicy | BackupPolicyLiteral | None

    backup_target_id: UUID | None
    """Attach a backup target (by id) to a database that has none yet, which
    enables its backups. Refused with 409 once it archives somewhere: moving
    it would strand its backups on the old target. Re-sending the current
    target is a no-op. `None` leaves the current target unchanged."""

    configuration: ConfigurationModel | ConfigurationModelLiteral | None

    description: str | None
    """Optional description (DB-only, not stored in CRD)"""

    expose_to_internet: bool | None
    """When false, no external NodePort Service is created and no public endpoint
    is published. Flippable after creation."""

    node_tier: NodeTier | NodeTierLiteral | None

    pitr: PitrRequest | PitrRequestParam | None

    storage_capacity: int | None
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None
    """User-defined tags (DB-only, not stored in CRD)"""
