# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TagOptions(BaseModel):
    """The distinct tags of the rows a list can show, for its tag facet."""

    tags: list[str]
    """Sorted, each once."""
