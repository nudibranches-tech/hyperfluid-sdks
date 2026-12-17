# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineScheduleRequest(BaseModel):
    """Change only when a pipeline runs: the edit every pipeline accepts."""

    schedule: str
    """Cron expression or `"one_off"`, of the same kind as the current one."""
