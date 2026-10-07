# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FixableCounts(BaseModel):
    """The `FixableCounts` object."""

    critical: int

    high: int

    total: int
