# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .run_limits_view import RunLimitsView
    from .run_stage_entry import RunStageEntry
    from .run_timeline_build import RunTimelineBuild
    from .run_usage import RunUsage
    from .ygg_run_status import YggRunStatus


@dataclasses.dataclass(kw_only=True)
class RunTimelineView(BaseModel):
    """`GET …/runs/{id}/timeline`."""

    created_at: datetime
    """"Build it" (or the instruction): the run was queued."""

    run_id: UUID

    stages: list[RunStageEntry]
    """Each change of status or stage, the oldest first."""

    status: YggRunStatus

    usage: RunUsage

    build: RunTimelineBuild | None = None

    finished_at: datetime | None = None

    last_activity_at: datetime | None = None
    """The latest moment anything happened in the run's session or a subagent's."""

    limits: RunLimitsView | None = None

    preview_ready_at: datetime | None = None
    """When the Preview of the Change was up on that Build; absent while it is not."""
