# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentMemoryResponse(BaseModel):
    """Whether this agent has its conversation memory, as the POD reports it."""

    configured: bool | None = None
    """Whether a conversation database was configured for this agent at all."""

    connected: bool | None = None
    """Whether it is connected right now. `true` means this agent remembers the
    conversation it is in."""
