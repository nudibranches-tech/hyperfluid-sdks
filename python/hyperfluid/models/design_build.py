# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_status import BuildStatus


@dataclasses.dataclass(kw_only=True)
class DesignBuild(BaseModel):
    """The Build a design is read from, as its origin chip names it."""

    commit_sha: str

    id: UUID

    status: BuildStatus

    change_id: UUID | None = None
    """The Change it built, where its tests and log are read; none for a Build of `main`."""

    finished_at: datetime | None = None
