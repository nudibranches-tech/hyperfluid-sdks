# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ForgeAlignmentResponse(BaseModel):
    """`GET /volume-backup-alignment`: which of the forge's points its database can come back to."""

    covered: list[str]
    """The completed points of the forge's volume whose time the archive reaches."""

    database_name: str

    proposed: str | None = None
    """The newest of them."""

    window_end: datetime | None = None
    """The latest: now while archiving is healthy, else the last base backup."""

    window_start: datetime | None = None
    """The earliest instant the database's archive replays to; `null` when it holds nothing."""
