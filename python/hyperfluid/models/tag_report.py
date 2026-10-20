# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matching_tag import MatchingTag


@dataclasses.dataclass(kw_only=True)
class TagReport(BaseModel):
    """How a tag pattern read the repository's tags."""

    ignored: list[str]
    """Tags the pattern does not read (at most 50)."""

    ignored_count: int

    matching: list[MatchingTag]
    """Matching tags, highest version first (at most 50)."""

    matching_count: int

    selected: str | None = None
    """The tag that would be deployed."""
