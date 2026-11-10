# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DecisionUsage(BaseModel):
    """The `DecisionUsage` object."""

    decisions: int

    prompt_tokens: int
