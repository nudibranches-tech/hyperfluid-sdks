# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftEventQuestionVariant(BaseModel):
    """A question the Assistant asks before it guesses (a first draft only, at most five): the
    person picks one of the `choices` or says something else, and the answers refine the draft."""

    choices: list[str]

    id: str

    text: str

    type: t.Literal["question"] = "question"
