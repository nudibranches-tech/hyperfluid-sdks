# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .quota_profile_response import QuotaProfileResponse


@dataclasses.dataclass(kw_only=True)
class ListQuotaProfilesResponse(BaseModel):
    """The `ListQuotaProfilesResponse` object."""

    profiles: list[QuotaProfileResponse]
