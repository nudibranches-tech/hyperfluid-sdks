# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AgentDecisionUseDto(BaseModel):
    """One use of a decision model."""

    model: str
    """Shared decision model or flavor name, e.g. `decide-s`."""

    threshold: float | None = None
    """Probability to reach, strictly between 0 and 1. Absent = runtime default."""


class _AgentDecisionUseDtoParamRequired(t.TypedDict):
    model: str
    """Shared decision model or flavor name, e.g. `decide-s`."""


class AgentDecisionUseDtoParam(_AgentDecisionUseDtoParamRequired, total=False):
    """The JSON of :class:`AgentDecisionUseDto` as a dict, keyed by its JSON names: methods take either."""

    threshold: float | None
    """Probability to reach, strictly between 0 and 1. Absent = runtime default."""
