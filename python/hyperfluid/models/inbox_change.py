# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InboxChange(BaseModel):
    """The Change a row is about."""

    id: UUID

    number: int

    title: str
