# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PeerCallUsage(BaseModel):
    """What a call used, and how that is known."""

    counted: str
    """`reported` by the engine, `estimated`, `interrupted`, `abandoned`,
    `not_metered` or `unanswered`."""

    cached_tokens: int | None = None

    completion_tokens: int | None = None

    prompt_tokens: int | None = None

    quantity: int | None = None

    unit: str | None = None
    """`documents`, `characters`, `images` or `audio_seconds`, for a call that
    is not counted in tokens."""
