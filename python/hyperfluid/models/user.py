# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class User(BaseModel):
    """The `User` object."""

    created_at: datetime

    email: str

    first_name: str

    id: UUID

    last_name: str
