# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ChangelogEntryResponse(BaseModel):
    """One release note as tenants see it. Deliberately narrower than the stored
    row: `published` is always true here, and `created_at`/`updated_at` are
    authoring metadata that would only invite the console to display an edit
    date instead of the release date."""

    acknowledged: bool
    """Whether the calling user has already read this entry, on any browser.
    Always false for a service account, which has no read state."""

    announce: bool
    """False for entries that belong in the history without popping the
    what's-new dialog (a small patch note)."""

    body_markdown: str

    id: UUID
    """Stable identity, and the console's "already seen" key — unchanged by
    edits to the body, so amending a note does not re-notify every user."""

    published_at: datetime

    title: str

    version: str
