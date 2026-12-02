# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdPauseInfo(BaseModel):
    """The `ArgocdPauseInfo` object."""

    at: datetime

    by_name: str

    by_user_id: UUID

    reason: str
