# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision_answer import DecisionAnswer
    from .decision_usage import DecisionUsage


@dataclasses.dataclass(kw_only=True)
class DecisionResponse(BaseModel):
    """The `DecisionResponse` object."""

    answers: list[DecisionAnswer]
    """One per question, in request order."""

    id: str
    """`dec-<uuid v4>` (the gateway request id)."""

    model: str
    """The name the caller addressed (flavor or model)."""

    object: str
    """Always `decision`."""

    usage: DecisionUsage
