# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SystemOneAnswerScoreVariant(BaseModel):
    """The `SystemOneAnswerScoreVariant` object."""

    confidence: float

    legend: dict[str, t.Any]
    """Level index (`"0"`, `"1"`, …) → the requested level."""

    probabilities: dict[str, float]
    """Level index → probability, summing to 1."""

    score: float
    """Expected level: the probability-weighted average of the level indexes."""

    type: t.Literal["score"] = "score"
