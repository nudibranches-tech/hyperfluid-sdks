# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MatchingTag(BaseModel):
    """A tag the pattern matched, with the version it read."""

    name: str

    version: str
