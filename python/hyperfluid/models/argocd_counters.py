# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdCounters(BaseModel):
    """The `ArgocdCounters` object."""

    failing: int

    out_of_sync: int

    paused: int

    synced: int

    total: int
