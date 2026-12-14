# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ReleaseRef(BaseModel):
    """A release named by its number, as a Change's "Live in Release N" links it."""

    id: UUID

    patch: int

    number: int | None = None
