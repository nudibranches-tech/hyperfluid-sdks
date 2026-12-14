# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FindingBox(BaseModel):
    """Where a finding is on the render, in CSS pixels of its width."""

    h: int

    w: int

    x: int

    y: int
