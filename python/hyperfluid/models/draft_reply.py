# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftReply(BaseModel):
    """The Builder's answer, in plain words."""

    answer: str
