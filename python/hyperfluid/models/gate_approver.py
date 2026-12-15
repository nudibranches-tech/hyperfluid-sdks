# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GateApprover(BaseModel):
    """A person whose approval counts."""

    at: datetime

    name: str

    user_id: UUID
