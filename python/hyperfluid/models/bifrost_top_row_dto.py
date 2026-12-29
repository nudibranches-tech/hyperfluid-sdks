# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostTopRowDto(BaseModel):
    """The `BifrostTopRowDto` object."""

    key: str
    """The dimension's key. For `dimension=table` or `tier`, a blank or "unclassified" key means
    that the table of these queries is not known."""

    queries: int

    rows: int | None = None
