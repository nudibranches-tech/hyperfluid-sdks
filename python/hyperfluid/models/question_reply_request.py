# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class QuestionReplyRequest(BaseModel):
    """The `QuestionReplyRequest` object."""

    answers: list[list[str]]
    """User answers in the order of the request's questions. Each answer is
    the list of selected option labels (or one custom free-text answer);
    a single-select question sends a one-element list."""
