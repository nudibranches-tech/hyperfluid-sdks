# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .preview_state import PreviewState


@dataclasses.dataclass(kw_only=True)
class PreviewView(BaseModel):
    """The running Preview of a Change: its own app, built from one Build, seeded with sample data."""

    app_slug: str
    """The app's name: `<slug>-c<n>`."""

    last_build_at: datetime

    state: PreviewState

    build_id: UUID | None = None

    commit_sha: str | None = None
    """The commit the Build behind it built."""

    error: str | None = None
    """What went wrong, with the app's last events, when it failed."""

    url: str | None = None
