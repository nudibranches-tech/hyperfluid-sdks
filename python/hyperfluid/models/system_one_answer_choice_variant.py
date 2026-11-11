# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SystemOneAnswerChoiceVariant(BaseModel):
    """The `SystemOneAnswerChoiceVariant` object."""

    choice: str
    """The most probable choice name (the first one on a tie)."""

    confidence: float

    probabilities: dict[str, float]
    """Every choice of the question, keyed by name, summing to 1."""

    type: t.Literal["choice"] = "choice"
