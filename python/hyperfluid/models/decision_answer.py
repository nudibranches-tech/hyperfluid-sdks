# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .option_probability import OptionProbability
    from .question_kind import QuestionKind


@dataclasses.dataclass(kw_only=True)
class DecisionAnswer(BaseModel):
    """The `DecisionAnswer` object."""

    index: int

    options: list[OptionProbability]
    """Sums to 1 (±1e-9). `choice`: request order. `noul`/`score`: [yes, no]."""

    type: QuestionKind

    id: str | None = None

    label: str | None = None
    """Top option for `choice`/`noul`; absent for `score`."""

    score: float | None = None
    """`score` only: P(yes) in [0,1]."""
