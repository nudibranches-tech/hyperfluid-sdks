# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestScheduleVariant(BaseModel):
    """Only the schedule, for a pipeline whose settings have no editor."""

    schedule: str
    """Cron expression or `"one_off"`, of the same kind as the current one."""

    type: t.Literal["schedule"] = "schedule"


class UpdatePipelineConfigRequestScheduleVariantParam(t.TypedDict):
    """The JSON of :class:`UpdatePipelineConfigRequestScheduleVariant` as a dict, keyed by its JSON names: methods take either."""

    schedule: str
    """Cron expression or `"one_off"`, of the same kind as the current one."""

    type: t.Literal["schedule"]
