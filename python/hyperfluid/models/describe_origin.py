# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .origin_source import OriginSource


@dataclasses.dataclass(kw_only=True)
class DescribeOrigin(BaseModel):
    """The origin chip of a proposal: "yggdrasil.yaml l.4", "migrations/…_batches.sql l.3",
    "Template Internal web app (Python) 1", "A-2 role 'QC lead'", "Crawled /batches · Build b-…",
    "AI · app/routes.py l.12–40"."""

    source: OriginSource

    build_id: UUID | None = None
    """The Build a crawled page was rendered from."""

    detail: str | None = None
    """What the source says: the role's words, the crawled page, the template's name."""

    item: str | None = None
    """The item it was read from (`a2`)."""

    line: int | None = None
    """The first line (1-based)."""

    line_end: int | None = None
    """The last line, when it spans several."""

    path: str | None = None
    """The file (from the repository root), or the template's id."""
