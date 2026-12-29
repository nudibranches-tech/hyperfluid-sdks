# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkJobGraphEdge(BaseModel):
    """The `FlinkJobGraphEdge` object."""

    ship_strategy: str

    source: str

    target: str
