# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .quota_capacity_dimension import QuotaCapacityDimension
    from .quota_status import QuotaStatus


@dataclasses.dataclass(kw_only=True)
class CapacityUsageItemResponse(BaseModel):
    """The `CapacityUsageItemResponse` object."""

    current: int

    dimension: QuotaCapacityDimension

    limit: int

    percentage: float
    """Usage percentage (0-100+) based on post-admission value (current + requested),
    or -1 if unlimited (limit < 0)."""

    requested: int

    status: QuotaStatus

    unit: str
    """Canonical display unit for the dimension's values (millicores / MiB / GiB)."""
