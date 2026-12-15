# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .instruction_file_status import InstructionFileStatus


@dataclasses.dataclass(kw_only=True)
class InstructionFile(BaseModel):
    """A file a run changed, between the head it started from and the head it pushed."""

    path: str

    status: InstructionFileStatus

    additions: int | None = None
    """Lines added; absent when the forge does not count them."""

    deletions: int | None = None
