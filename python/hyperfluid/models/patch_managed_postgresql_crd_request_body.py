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
    from .placement_edit_dto import PlacementEditDto, PlacementEditDtoParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class PatchManagedPostgresqlCrdRequestBody(BaseModel):
    """The `PatchManagedPostgresqlCrdRequestBody` object."""

    backup_placement: BackupPlacement | BackupPlacementLiteral | None | Unset = UNSET

    backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET

    backup_target_id: UUID | None | Unset = UNSET
    """Attach a backup target (by id) to a database that has none yet, which
    enables its backups. Refused with 409 once it archives somewhere: moving
    it would strand its backups on the old target. Re-sending the current
    target is a no-op. Absent leaves the current target unchanged."""

    configuration: ConfigurationModel | ConfigurationModelLiteral | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description"""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    expose_to_internet: bool | None | Unset = UNSET
    """When false, no external NodePort Service is created and no public endpoint
    is published. Flippable after creation."""

    identity_login: bool | None | Unset = UNSET
    """`true` lets the organization's members who hold
    `managed_postgresql:sql_read` or `managed_postgresql:sql_write` on this
    database sign in to it with their own account; `false` takes the field
    off the resource. Either way the instances restart one at a time.
    Absent leaves it unchanged. `true` needs PostgreSQL or PostGIS 18 and
    the organization's `managed_postgresql_identity_login` security rule;
    `false` is always accepted."""

    node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET

    pitr: PitrRequest | PitrRequestParam | None | Unset = UNSET

    placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET

    port_forward: bool | None | Unset = UNSET
    """`true` lets principals holding
    `managed_postgresql:port_forward` on this database open
    `hfctl port-forward` tunnels to its PostgreSQL port; `false` turns it
    off (written to the resource as `false`). Absent leaves it unchanged.
    `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform
    administrator keeps the `managed_postgresql_port_forward` security rule
    off; `false` is always accepted."""

    storage_capacity: int | None | Unset = UNSET
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags"""


class PatchManagedPostgresqlCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchManagedPostgresqlCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    backup_placement: BackupPlacement | BackupPlacementLiteral | None

    backup_policy: BackupPolicy | BackupPolicyLiteral | None

    backup_target_id: UUID | None
    """Attach a backup target (by id) to a database that has none yet, which
    enables its backups. Refused with 409 once it archives somewhere: moving
    it would strand its backups on the old target. Re-sending the current
    target is a no-op. Absent leaves the current target unchanged."""

    configuration: ConfigurationModel | ConfigurationModelLiteral | None

    description: str | None
    """Optional description"""

    egress: WorkloadEgress | WorkloadEgressParam | None

    expose_to_internet: bool | None
    """When false, no external NodePort Service is created and no public endpoint
    is published. Flippable after creation."""

    identity_login: bool | None
    """`true` lets the organization's members who hold
    `managed_postgresql:sql_read` or `managed_postgresql:sql_write` on this
    database sign in to it with their own account; `false` takes the field
    off the resource. Either way the instances restart one at a time.
    Absent leaves it unchanged. `true` needs PostgreSQL or PostGIS 18 and
    the organization's `managed_postgresql_identity_login` security rule;
    `false` is always accepted."""

    node_tier: NodeTier | NodeTierLiteral | None

    pitr: PitrRequest | PitrRequestParam | None

    placement: PlacementEditDto | PlacementEditDtoParam | None

    port_forward: bool | None
    """`true` lets principals holding
    `managed_postgresql:port_forward` on this database open
    `hfctl port-forward` tunnels to its PostgreSQL port; `false` turns it
    off (written to the resource as `false`). Absent leaves it unchanged.
    `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform
    administrator keeps the `managed_postgresql_port_forward` security rule
    off; `false` is always accepted."""

    storage_capacity: int | None
    """Storage capacity in GB (1-30)"""

    tags: list[str] | None
    """User-defined tags"""
