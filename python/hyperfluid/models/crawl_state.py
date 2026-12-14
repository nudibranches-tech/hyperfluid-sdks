# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .crawl_state_kind import CrawlStateKind


@dataclasses.dataclass(kw_only=True)
class CrawlState(BaseModel):
    """The discover crawl of `main`'s Build."""

    state: CrawlStateKind

    at: datetime | None = None

    build_id: UUID | None = None

    commit_sha: str | None = None
    """The commit of `main` the Build built."""

    pages: int | None = None
    """The page templates it found."""

    reason: str | None = None
    """Why it was not asked or failed: `no_capture`, `no_build`, `build_not_built`,
    `screens_captured`, `build_repo_outdated`, or the error in words."""
