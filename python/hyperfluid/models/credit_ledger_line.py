# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreditLedgerLine(BaseModel):
    """One line of the statement."""

    amount_micro_credits: int

    balance_after_micro_credits: int

    created_at: datetime

    id: UUID

    kind: str

    actor: str | None = None
    """Who authorised it. `None` for machine-written spend lines, which are
    attributed by principal instead."""

    audio_seconds: int | None = None
    """Seconds of audio a transcription debit paid for (ADR-0075). `None` on
    every other line."""

    completion_tokens: int | None = None

    decisions: int | None = None
    """Decisions a decision-model debit paid for (decision-models.md
    section 7). `None` on every other line."""

    model_id: str | None = None

    note: str | None = None

    principal_id: str | None = None

    principal_type: str | None = None

    prompt_tokens: int | None = None
