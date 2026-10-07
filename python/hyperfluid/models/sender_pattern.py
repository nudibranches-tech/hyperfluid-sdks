# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SenderPattern(BaseModel):
    """A sender pattern used to filter inbound email by the `From` address.
    The pattern is matched case-insensitively as an exact address or domain suffix."""

    pattern: str
