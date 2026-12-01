# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeContextUsage(BaseModel):
    """How much of the model's context the conversation uses, from the last
    assistant message's tokens."""

    cache_read: int

    cache_write: int

    input: int

    output: int

    reasoning: int

    used_tokens: int
    """input + cache read + output + reasoning."""

    cost: float | None = None
    """Cost of the conversation so far, in USD, when reported."""

    limit_tokens: int | None = None
    """The model's context window, when known."""

    model: str | None = None
    """The model of the last assistant message, `<provider>/<model>`."""
