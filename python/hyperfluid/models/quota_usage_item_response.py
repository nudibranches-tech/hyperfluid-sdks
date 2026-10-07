# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .quota_resource_type import QuotaResourceType
    from .quota_status import QuotaStatus


@dataclasses.dataclass(kw_only=True)
class QuotaUsageItemResponse(BaseModel):
    """The `QuotaUsageItemResponse` object."""

    current: int

    limit: int

    percentage: float
    """Usage percentage (0-100+), -1 if unlimited"""

    resource_type: QuotaResourceType

    status: QuotaStatus
