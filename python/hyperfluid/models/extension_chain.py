# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExtensionChain(BaseModel):
    """How many times the slot was lengthened and for how long in all, inside the
    window the extension cap counts (D-C2-8)."""

    count: int

    cumulative_hours: int
