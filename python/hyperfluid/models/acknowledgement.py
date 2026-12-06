# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Acknowledgement(BaseModel):
    """Who acknowledged a change, and when."""

    at: datetime

    display: str

    by: UUID | None = None
