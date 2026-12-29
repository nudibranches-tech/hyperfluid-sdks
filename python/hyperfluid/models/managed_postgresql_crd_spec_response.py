# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .effective_volume_backend import EffectiveVolumeBackend
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlCrdSpecResponse(BaseModel):
    """The `ManagedPostgresqlCrdSpecResponse` object."""

    enable_superuser_access: bool

    engine: str

    expose_to_internet: bool

    has_backup: bool

    has_backup_target: bool
    """Whether the database archives somewhere: its `spec.backupTarget`, or
    the target the platform placed it on. Without one, no backup can run."""

    has_pooler: bool

    instances: int

    platform_placed: bool
    """The platform chooses its backup target (`spec.backupPlacement:
    platform`), whether or not it has placed it on one yet."""

    storage_size: str

    version: str

    backup_retention: str | None = None

    backup_schedule: str | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    effective_volume_backend: EffectiveVolumeBackend | None = None

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    placement_group: str | None = None
    """The placement group the owner chose, `spec.placementGroup`.
    Absent: the database takes the defaults (where it runs is in the
    instance's `placement`)."""

    port_forward: bool | None = None
    """`spec.portForward` is on, so principals holding
    `managed_postgresql:port_forward` on this database may open
    `hfctl port-forward` tunnels to its PostgreSQL port. `false` when the
    owner never set it. Absent (an older console) reads as off."""

    port_forward_allowed: bool | None = None
    """Whether the effective `managed_postgresql_port_forward` security rule
    lets the flag take effect for this organization (it folds in the
    platform-wide `port_forward` rule and the availability). Off means
    port forwarding is disabled by the platform administrator, whatever
    `port_forward` says. Read-only, never accepted as input. An older
    console does not send it."""

    storage_class: str | None = None
