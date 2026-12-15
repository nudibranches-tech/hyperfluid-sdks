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
class RunTimelineBuild(BaseModel):
    """The Build of the commit a run pushed."""

    id: UUID

    queued_at: datetime
    """Queued: `started_at` is when a runner took it."""

    status: BuildStatus

    finished_at: datetime | None = None

    started_at: datetime | None = None
