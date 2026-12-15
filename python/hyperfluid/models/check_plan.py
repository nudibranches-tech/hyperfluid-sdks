# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .check_plan_state import CheckPlanState
    from .planned_step import PlannedStep
    from .unwritten_reason import UnwrittenReason


@dataclasses.dataclass(kw_only=True)
class CheckPlan(BaseModel):
    """The check a release carries for one Example of its Spec version."""

    example: str

    state: CheckPlanState

    steps: list[PlannedStep]
    """The steps of a written check, in order; empty otherwise."""

    reason: str | None = None
    """What the model or the Spec said, as it said it (an error, the refused fields)."""

    reason_code: UnwrittenReason | None = None
