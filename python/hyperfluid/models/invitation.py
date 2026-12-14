# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Invitation(BaseModel):
    """The `Invitation` object."""

    email: str

    id: str

    roles: list[str]

    status: str

    expires_at: int | None = None
    """Seconds since the epoch."""
