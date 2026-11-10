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
class HarborBudgetCell(BaseModel):
    """One harbor budget cell, with the organization's limit at the same level."""

    budget: int
    """The budget, GiB, `-1` = unlimited."""

    clipped: bool
    """The organization's limit is the tighter one, so it clips the budget
    (an org limit lowered below a budget never rewrites the budget)."""

    effective: int
    """`min(budget, organization limit)`: what actually bounds the harbor at
    this level. `-1` = unlimited."""

    key: str
    """`total_gb`, `by_backend.<backend>` or `by_product.<Product>`."""

    over_limit: bool

    scope: StorageLimitScope

    status: QuotaStatus

    usage: int
    """GiB the harbor holds at this level."""

    backend: str | None = None

    organization_limit: int | None = None
    """The organization's effective limit at the same level, when it has one
    (`-1` = unlimited). `total_gb` has none: it counts Kafka, which
    `max_storage_gb` does not, so the two are not compared."""

    product: VolumeProduct | None = None
