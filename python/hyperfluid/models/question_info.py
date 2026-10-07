# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .question_option import QuestionOption


@dataclasses.dataclass(kw_only=True)
class QuestionInfo(BaseModel):
    """One question inside a pending question request."""

    custom: bool
    """True when a free-text custom answer is allowed (opencode defaults to
    allowing it when the field is absent)."""

    header: str
    """Very short label (chip/tag) for the question."""

    multiple: bool
    """True when several options may be selected."""

    options: list[QuestionOption]
    """The available choices."""

    question: str
    """The complete question to ask the user."""
