# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .changelog_entry_response import ChangelogEntryResponse


@dataclasses.dataclass(kw_only=True)
class ListChangelogsResponse(BaseModel):
    """The `ListChangelogsResponse` object."""

    entries: list[ChangelogEntryResponse]
    """Newest first."""
