# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .instruction_choice import InstructionChoice
    from .instruction_outcome import InstructionOutcome
    from .plan_view import PlanView
    from .proposal_view import ProposalView
    from .run_view import RunView


@dataclasses.dataclass(kw_only=True)
class InstructionResult(BaseModel):
    """The `InstructionResult` object."""

    change_id: UUID
    """The Change the instruction went into: another one when the person chose a new change."""

    choices: list[InstructionChoice]
    """The ways the Builder offers to go, each with what it would need approved: the person picks
    one (`answered`). Empty otherwise."""

    outcome: InstructionOutcome

    answer: str | None = None
    """The Builder's answer to a question (`answered`); its question, when it asks one with
    `choices`."""

    plan: PlanView | None = None

    proposal: ProposalView | None = None

    run: RunView | None = None
