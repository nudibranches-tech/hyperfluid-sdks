# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class QuestionOption(BaseModel):
    """One selectable choice of a question."""

    description: str
    """Explanation of what choosing this option means."""

    label: str
    """Display text (short, 1–5 words)."""
