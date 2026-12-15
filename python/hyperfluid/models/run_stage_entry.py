# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .run_stage import RunStage
    from .ygg_run_status import YggRunStatus


@dataclasses.dataclass(kw_only=True)
class RunStageEntry(BaseModel):
    """One change of a run's status or stage, at its time. A run's stage lasts until the next entry
    (or until the run ended); an entry with no stage is a wait (`queued`) or the end (`succeeded`,
    `failed`…)."""

    at: datetime

    status: YggRunStatus

    stage: RunStage | None = None
