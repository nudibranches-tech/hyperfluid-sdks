# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .quota_status import QuotaStatus
    from .storage_limit_scope import StorageLimitScope
    from .volume_product import VolumeProduct


@dataclasses.dataclass(kw_only=True)
class StorageLimitCell(BaseModel):
    """One cell of the organization's limits."""

    inert: bool
    """The key names a backend this cluster does not have: the limit is
    inert (a plan is platform-wide, so this is legal, just worth a look)."""

    key: str
    """The key in `storage_limits`, e.g. `by_backend.ceph-block`."""

    over_limit: bool
    """Usage is above the effective limit (a limit lowered below what is in
    use). Nothing is deleted; the cell just cannot grow."""

    scope: StorageLimitScope

    status: QuotaStatus

    unit: str
    """`GiB` or `volumes`."""

    backend: str | None = None

    effective: int | None = None
    """What applies, `-1` = unlimited. Absent: no limit at this cell."""

    override_limit: int | None = None
    """The organization's override, `-1` = unlimited. Absent: none, or the
    view carries no plan provenance."""

    plan: int | None = None
    """The plan's value, `-1` = unlimited. Absent: the plan sets none, or the
    view carries no plan provenance."""

    product: VolumeProduct | None = None

    usage: int | None = None
    """What is in use at this cell. Absent for `max_volume_gb` (a per-volume
    ceiling has no running total)."""
