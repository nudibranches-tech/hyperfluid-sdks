# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ChangeLine(BaseModel):
    """The Change a Spec version came from, as an origin chip names it."""

    id: UUID

    number: int

    title: str
