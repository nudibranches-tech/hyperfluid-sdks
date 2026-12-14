# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunUsage(BaseModel):
    """What a run read, wrote and cost."""

    tokens_in: int
    """Every token read: fresh input and prompt cache."""

    tokens_out: int
    """Written: output and reasoning."""

    cost_micros: int | None = None
    """In millionths of a US dollar, at opencode's rates for the model; absent
    when the model's price is unknown."""

    model: str | None = None

    tokens_cache_read: int | None = None
    """Read from the prompt cache. A long run that reads none resends its whole context at full
    price every step: the cache is missing."""

    tokens_cache_write: int | None = None
    """Written to the prompt cache."""

    tokens_fresh: int | None = None
    """What was read at full price: `tokens_in` less the cache. Absent for a run that did not
    record its cache usage."""
