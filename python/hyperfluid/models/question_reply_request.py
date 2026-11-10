# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class QuestionReplyRequest(BaseModel):
    """The `QuestionReplyRequest` object."""

    answers: list[list[str]]
    """User answers in the order of the request's questions. Each answer is
    the list of selected option labels (or one custom free-text answer);
    a single-select question sends a one-element list."""


class QuestionReplyRequestParam(t.TypedDict):
    """The JSON of :class:`QuestionReplyRequest` as a dict, keyed by its JSON names: methods take either."""

    answers: list[list[str]]
    """User answers in the order of the request's questions. Each answer is
    the list of selected option labels (or one custom free-text answer);
    a single-select question sends a one-element list."""
