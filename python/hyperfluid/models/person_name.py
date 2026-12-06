# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PersonName(BaseModel):
    """A member as an impact names them: a name, never an address."""

    display: str

    user_id: UUID
