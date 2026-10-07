# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UserDenialCount(BaseModel):
    """Count of denials for a user."""

    count: int

    user_id: str
