# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CopilotTurn(BaseModel):
    """One prior exchange, replayed to the model so iteration has context
    ("add the same for 2025") without the client resending full widgets
    (issue #2955)."""

    content: str

    role: str
    """"user" or "assistant"."""
