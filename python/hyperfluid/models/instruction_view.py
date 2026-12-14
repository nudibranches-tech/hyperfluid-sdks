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
    from .instruction_kind import InstructionKind
    from .instruction_refusal import InstructionRefusal
    from .instruction_row_state import InstructionRowState


@dataclasses.dataclass(kw_only=True)
class InstructionView(BaseModel):
    """`POST …/instructions` (202): the instruction, kept, in `reading`."""

    at: datetime

    by: UUID
    """Who gave it."""

    change_id: UUID

    choices: list[InstructionChoice]
    """The ways the Builder offers to go, each with what it would need approved."""

    edits: int
    """How many edits wait for the person (`proposed`, `needs_choice`)."""

    id: UUID

    state: InstructionRowState

    task_keys: list[str]
    """The Tasks of that run, by key (`t1`)."""

    text: str

    updated_at: datetime

    answer: str | None = None
    """The Builder's answer, when it was a question (`answered`); its question when it offers
    `choices`."""

    chosen: int | None = None
    """The choice the person picked, 0-based."""

    error: InstructionRefusal | None = None

    kind: InstructionKind | None = None

    moved_to: UUID | None = None
    """The new Change the edits went into, when the person chose a new change."""

    run_id: UUID | None = None
    """The run it started (`building`)."""

    target: InstructTarget | None = None
