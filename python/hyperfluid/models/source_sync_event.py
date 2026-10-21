# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .source_sync_kind import SourceSyncKind


@dataclasses.dataclass(kw_only=True)
class SourceSyncEvent(BaseModel):
    """One row of the sync history."""

    attempts: int
    """How many consecutive checks reported this same event."""

    first_seen_at: datetime

    id: UUID

    kind: SourceSyncKind

    last_seen_at: datetime

    commit_author: str | None = None

    commit_message: str | None = None

    entry_hash: str | None = None

    error: str | None = None
    """Why a `failed` or `warning` event was recorded."""

    image: str | None = None
    """Image reference an `applied` event rolled out, or an `available` one
    found."""

    previous_image: str | None = None
    """Image reference running before an `applied` event."""

    revision: str | None = None
    """Commit the event is about, when there is one."""
