# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .investigation_subject_view import InvestigationSubjectView
    from .log_investigation_event import LogInvestigationEvent
    from .log_investigation_result import LogInvestigationResult
    from .log_view import LogView
    from .masked_count import MaskedCount
    from .pause_reason import PauseReason
    from .run_outcome import RunOutcome
    from .run_status import RunStatus
    from .selected_log_line import SelectedLogLine


@dataclasses.dataclass(kw_only=True)
class LogInvestigationResponse(BaseModel):
    """The `LogInvestigationResponse` object."""

    created_at: datetime

    elapsed_ms: int

    events: list[LogInvestigationEvent]

    id: UUID

    lines: list[SelectedLogLine]
    """The lines the run started from, as masked before they reached the model."""

    masked: MaskedCount

    model: str

    status: RunStatus

    step: int

    steps_max: int

    subject: InvestigationSubjectView

    tokens_max: int

    tokens_used: int

    turn: int

    view: LogView

    feedback_useful: bool | None = None

    finished_at: datetime | None = None

    outcome: RunOutcome | None = None

    pause_reason: PauseReason | None = None

    question: str | None = None

    result: LogInvestigationResult | None = None
