# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessageRetry(BaseModel):
    """A provider call failed and the engine tries again. It sits on a message
    that is still streaming."""

    at: str
    """ISO-8601 time of the attempt, empty when unknown."""

    attempt: int
    """The attempt about to run, starting at 2."""

    error: str
    """What the failed attempt reported."""
