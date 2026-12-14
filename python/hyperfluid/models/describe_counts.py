# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DescribeCounts(BaseModel):
    """How many proposals stand where."""

    dropped: int

    from_files: int
    """Proposed, read from files (not the Assistant), and keepable: "Keep all from files (n)"."""

    kept: int

    proposed: int
