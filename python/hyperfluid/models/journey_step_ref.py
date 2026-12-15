# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class JourneyStepRef(BaseModel):
    """The step of a Journey that goes through a Screen ("J-1 · step 2")."""

    journey: str

    step: int
    """From 1."""

    title: str
