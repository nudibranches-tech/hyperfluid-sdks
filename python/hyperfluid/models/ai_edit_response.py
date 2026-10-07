# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiEditResponse(BaseModel):
    """The `AiEditResponse` object."""

    edited_code: str
    """The rewritten selection — what the editor diffs against the original."""

    model: str
    """The model that produced it."""
