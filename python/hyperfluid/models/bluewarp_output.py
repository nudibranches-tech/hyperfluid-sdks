# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BluewarpOutput(BaseModel):
    """The fixed output of increment 1, scaled in the page."""

    fps: int

    height: int

    width: int
