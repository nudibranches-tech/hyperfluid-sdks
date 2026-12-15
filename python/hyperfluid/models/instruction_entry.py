# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .instruct_target import InstructTarget
    from .instruction_choice import InstructionChoice
    from .instruction_refusal import InstructionRefusal
    from .instruction_run import InstructionRun
    from .instruction_state import InstructionState
    from .proposal_kind import ProposalKind
    from .proposed_item_ref import ProposedItemRef


@dataclasses.dataclass(kw_only=True)
class InstructionEntry(BaseModel):
    """One instruction to the Builder and what came of it, the oldest first."""

    at: datetime
    """When it was given."""

    choices: list[InstructionChoice]
    """The ways the Builder offers to go, each with what it would need approved; the person picks
    one (`POST …/instructions/{id}/choose`)."""

    dropped: int
    """How many proposed edits were dropped."""

    kept: list[str]
    """The items written to the branch for it, by key."""

    pending: bool
    """It is the proposal that waits on the Change now."""

    proposed: list[ProposedItemRef]
    """The Spec edits the Builder proposed for it."""

    state: InstructionState

    answer: str | None = None
    """The Builder's answer, when it was a question (`answered`); its question when it offers
    `choices`."""

    by: UUID | None = None
    """Who gave it."""

    chosen: int | None = None
    """The choice the person picked, 0-based."""

    error: InstructionRefusal | None = None

    from_run: UUID | None = None
    """The run whose gaps these Spec edits are: no person gave this instruction, the Builder
    proposed what the Spec lacked for that run's Tasks."""

    id: UUID | None = None
    """The kept instruction (W4-E1); absent for one given before instructions were kept, or for a
    run started without one."""

    moved_to: UUID | None = None
    """The new Change its edits went into, when the person chose a new change."""

    proposal_kind: ProposalKind | None = None

    run: InstructionRun | None = None

    target: InstructTarget | None = None

    text: str | None = None
    """The person's words; absent for a run started without one (Build it)."""
