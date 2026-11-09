# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .question_kind import QuestionKind, QuestionKindLiteral


@dataclasses.dataclass(kw_only=True)
class DecisionQuestion(BaseModel):
    """The `DecisionQuestion` object."""

    question: str

    type: QuestionKind

    id: str | None = None
    """Optional caller id, echoed back. Unique within a request, 1..=64 chars."""

    options: list[str] | None = None
    """`choice` only (2..=26, unique, 1..=128 chars each). Must be empty for `noul`/`score`."""


class _DecisionQuestionParamRequired(t.TypedDict):
    question: str

    type: QuestionKind | QuestionKindLiteral


class DecisionQuestionParam(_DecisionQuestionParamRequired, total=False):
    """The JSON of :class:`DecisionQuestion` as a dict, keyed by its JSON names: methods take either."""

    id: str | None
    """Optional caller id, echoed back. Unique within a request, 1..=64 chars."""

    options: list[str]
    """`choice` only (2..=26, unique, 1..=128 chars each). Must be empty for `noul`/`score`."""
