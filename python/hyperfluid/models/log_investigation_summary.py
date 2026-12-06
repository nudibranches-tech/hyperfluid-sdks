# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .investigation_subject_view import InvestigationSubjectView
    from .run_outcome import RunOutcome
    from .run_status import RunStatus


@dataclasses.dataclass(kw_only=True)
class LogInvestigationSummary(BaseModel):
    """The `LogInvestigationSummary` object."""

    created_at: datetime

    id: UUID

    status: RunStatus

    steps_total: int

    subject: InvestigationSubjectView

    feedback_useful: bool | None = None

    finished_at: datetime | None = None

    outcome: RunOutcome | None = None

    question: str | None = None
