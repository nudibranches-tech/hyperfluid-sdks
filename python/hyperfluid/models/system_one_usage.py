# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SystemOneUsage(BaseModel):
    """The `SystemOneUsage` object."""

    input_tokens: int

    output_tokens: int

    decisions: int | None = None
    """Hyperfluid: the number of answered questions, the billed unit."""
