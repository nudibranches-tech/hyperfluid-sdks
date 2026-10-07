# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .capacity_usage_item_response import CapacityUsageItemResponse
    from .quota_profile_response import QuotaProfileResponse
    from .quota_usage_item_response import QuotaUsageItemResponse


@dataclasses.dataclass(kw_only=True)
class OrganizationQuotaResponse(BaseModel):
    """The `OrganizationQuotaResponse` object."""

    capacity: list[CapacityUsageItemResponse]

    profile: QuotaProfileResponse

    usage: list[QuotaUsageItemResponse]
