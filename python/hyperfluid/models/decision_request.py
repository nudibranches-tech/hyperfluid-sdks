# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .decision_question import DecisionQuestion, DecisionQuestionParam


@dataclasses.dataclass(kw_only=True)
class DecisionRequest(BaseModel):
    """The `DecisionRequest` object."""

    questions: t.Sequence[DecisionQuestion | DecisionQuestionParam]

    state: str

    model: str | None | Unset = UNSET
    """Org-scoped surface only; ignored on per-model routes."""


class _DecisionRequestParamRequired(t.TypedDict):
    questions: t.Sequence[DecisionQuestion | DecisionQuestionParam]

    state: str


class DecisionRequestParam(_DecisionRequestParamRequired, total=False):
    """The JSON of :class:`DecisionRequest` as a dict, keyed by its JSON names: methods take either."""

    model: str | None
    """Org-scoped surface only; ignored on per-model routes."""
