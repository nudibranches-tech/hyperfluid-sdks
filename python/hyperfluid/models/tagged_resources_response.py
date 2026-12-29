# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tagged_resource import TaggedResource


@dataclasses.dataclass(kw_only=True)
class TaggedResourcesResponse(BaseModel):
    """The `TaggedResourcesResponse` object."""

    items: list[TaggedResource]
    """The resources, ordered by kind, then id. Fewer than
    `per_page`, or none, does not mean the end: `next_cursor` does."""

    next_cursor: str | None = None
    """Pass it back as `cursor`, with the same tags and kinds, for what
    follows. `null` when nothing does. When present, keep going, even
    after an empty page: only a part of the matches was examined."""
