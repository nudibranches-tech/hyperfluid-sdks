# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OptimizeStatusAck(BaseModel):
    """Whether a report actually moved a row."""

    updated: bool
