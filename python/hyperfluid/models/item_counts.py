# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ItemCounts(BaseModel):
    """How many Spec items the version adds, rewrites and removes."""

    added: int

    modified: int

    removed: int
