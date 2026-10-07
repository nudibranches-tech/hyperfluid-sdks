# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_denial_count import ResourceDenialCount
    from .user_denial_count import UserDenialCount


@dataclasses.dataclass(kw_only=True)
class SecuritySummaryResponse(BaseModel):
    """The `SecuritySummaryResponse` object."""

    allowed: int

    denied: int

    top_denied_resources: list[ResourceDenialCount]

    top_denied_users: list[UserDenialCount]

    total_attempts: int
