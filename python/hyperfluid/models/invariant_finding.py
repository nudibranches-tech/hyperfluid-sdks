# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvariantFinding(BaseModel):
    """One thing an invariant found."""

    message: str

    node: str
    """The node path it concerns."""

    refs: list[str]
    """Item keys it is about."""
