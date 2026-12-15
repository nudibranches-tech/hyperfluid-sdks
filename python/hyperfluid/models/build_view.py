# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_status import BuildStatus
    from .build_step import BuildStep
    from .build_test import BuildTest
    from .build_waiting import BuildWaiting
    from .capture_summary import CaptureSummary


@dataclasses.dataclass(kw_only=True)
class BuildView(BaseModel):
    """A Build as stored and shown."""

    commit_sha: str
    """The commit built."""

    covered_shas: list[str]
    """Later heads that differ only under `openspec/**`, which this Build stands for."""

    created_at: datetime

    digests: dict[str, str]
    """The image of each Part, by digest."""

    id: UUID

    product_id: UUID

    status: BuildStatus

    tests: list[BuildTest]

    capture: CaptureSummary | None = None

    change_id: UUID | None = None

    failed_part: str | None = None
    """The Part the Build failed at, when the failure is one Part's (`failed_step` is then stored
    as `image:<part>` / `tests:<part>`)."""

    failed_step: BuildStep | None = None

    finished_at: datetime | None = None

    log_tail: str | None = None
    """The end of the log, shown in plain words when the Build failed."""

    log_url: str | None = None

    started_at: datetime | None = None

    waiting: BuildWaiting | None = None
