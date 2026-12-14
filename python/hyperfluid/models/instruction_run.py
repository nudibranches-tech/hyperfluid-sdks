# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .instruction_build import InstructionBuild
    from .instruction_file import InstructionFile
    from .run_error import RunError
    from .ygg_run_status import YggRunStatus


@dataclasses.dataclass(kw_only=True)
class InstructionRun(BaseModel):
    """The run an instruction started, as its reply shows it."""

    created_at: datetime

    id: UUID

    nothing_to_change: bool

    number: int
    """Its number in the Change, the first run being 1: "Run 3"."""

    status: YggRunStatus

    build: InstructionBuild | None = None

    error: RunError | None = None

    files: list[InstructionFile] | None = None
    """The files it changed; absent when not known (no push yet, or the forge did not say)."""

    finished_at: datetime | None = None

    head_after: str | None = None

    head_before: str | None = None

    summary: str | None = None
    """What the Builder says it did, and the assumptions it made."""

    tasks: list[str] | None = None
    """The Tasks it carries, by key (`t1`); absent when it carries none the current Plan names."""
