# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pause_reason import PauseReason
    from .run_outcome import RunOutcome
    from .run_status import RunStatus


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventRunStatusVariant(BaseModel):
    """The `LogInvestigationEventRunStatusVariant` object."""

    elapsed_ms: int

    kind: t.Literal["run_status"] = "run_status"

    status: RunStatus

    step: int

    steps_max: int

    tokens_max: int

    tokens_used: int

    turn: int

    outcome: RunOutcome | None = None

    pause_reason: PauseReason | None = None
