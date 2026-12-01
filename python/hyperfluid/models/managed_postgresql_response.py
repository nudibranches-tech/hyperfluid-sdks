# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .earlier_recovery_window import EarlierRecoveryWindow
    from .resource_origin import ResourceOrigin
    from .workload_placement_view import WorkloadPlacementView


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlResponse(BaseModel):
    """The `ManagedPostgresqlResponse` object."""

    backup_policy: str

    backup_schedule_suspend: bool

    configuration: str

    created_at: datetime

    database_name: str

    engine: str

    harbor_id: UUID

    id: UUID

    instances: int

    name: str

    node_tier: str

    organization_id: UUID

    ready_instances: int

    slug: str

    storage_size: str

    tags: list[str]

    updated_at: datetime

    version: str

    archive_interval_seconds: int | None = None
    """How long this database may go without shipping a WAL segment, in
    seconds — its worst-case recovery point objective while idle.

    This is the value the running cluster is configured with, not the one
    its spec asks for, so it bounds a point-in-time restore picker on a fact
    rather than on an assumption. `0` means no forced segment switch, so
    nothing bounds the lag on an idle database; `null` means the platform
    has nothing to say — the database archives nowhere, or the operator has
    not reported on it yet."""

    backup_schedule: str | None = None

    backup_schedule_target: str | None = None

    conditions: t.Any = None

    current_primary: str | None = None

    description: str | None = None

    earlier_recovery_windows: list[EarlierRecoveryWindow] | None = None
    """Archives this database wrote before it moved to another backup target,
    each restorable to a point inside its span until `expires_at`."""

    external_endpoint: str | None = None

    first_recoverability_point: datetime | None = None
    """What barman says can actually be restored. All three are `null` on a
    database that archives nowhere; `first_recoverability_point` and
    `last_successful_backup_time` are both `null` on one that archives WAL
    and has never had a base backup — which is not restorable, however
    healthy its archiver looks. Right after a move to another target, the
    last backup is the earlier archive's until the new one has its own."""

    last_failed_backup_time: datetime | None = None

    last_successful_backup_time: datetime | None = None

    phase: str | None = None

    placement: WorkloadPlacementView | None = None

    read_endpoint: str | None = None

    source: ResourceOrigin | None = None

    write_endpoint: str | None = None
