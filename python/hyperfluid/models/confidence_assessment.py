# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .confidence import Confidence


@dataclasses.dataclass(kw_only=True)
class ConfidenceAssessment(BaseModel):
    """The `ConfidenceAssessment` object."""

    reason: str

    score: Confidence
