# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostTopRowDto(BaseModel):
    """The `BifrostTopRowDto` object."""

    key: str
    """The dimension's key. For `dimension=table`/`tier`, a blank/"unclassified"
    key means the underlying events had no captured `table` (raw-SQL paths
    — ADR-0022 non-goal, no SQL parser yet)."""

    queries: int

    rows: int | None = None
