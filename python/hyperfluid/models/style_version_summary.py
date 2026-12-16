# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StyleVersionSummary(BaseModel):
    """The `StyleVersionSummary` object."""

    published_at: datetime

    published_by: UUID

    published_by_name: str

    theme_sha256: str

    version: int

    note: str | None = None
