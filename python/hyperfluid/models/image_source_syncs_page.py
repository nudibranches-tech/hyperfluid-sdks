# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .source_sync_event import SourceSyncEvent


@dataclasses.dataclass(kw_only=True)
class ImageSourceSyncsPage(BaseModel):
    """The `ImageSourceSyncsPage` object."""

    items: list[SourceSyncEvent]
    """Newest first."""

    next_cursor: str | None = None
    """Pass back as `cursor` for the next page; absent on the last one."""
