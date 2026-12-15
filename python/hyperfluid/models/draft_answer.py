# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DraftAnswer(BaseModel):
    """An answer to a question the Assistant asked, or (without `question`) something the person added."""

    answer: str

    question: str | None | Unset = UNSET
    """The question as it was asked; absent for something the person added on their own."""


class _DraftAnswerParamRequired(t.TypedDict):
    answer: str


class DraftAnswerParam(_DraftAnswerParamRequired, total=False):
    """The JSON of :class:`DraftAnswer` as a dict, keyed by its JSON names: methods take either."""

    question: str | None
    """The question as it was asked; absent for something the person added on their own."""
