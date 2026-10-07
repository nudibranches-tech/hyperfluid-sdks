# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentSessionTurn(BaseModel):
    """One message of a transcript."""

    content: str

    created_at: datetime

    role: str
    """`user` or `assistant`."""
