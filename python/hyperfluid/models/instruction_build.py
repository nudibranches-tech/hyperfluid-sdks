# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_status import BuildStatus
    from .build_waiting import BuildWaiting
    from .item_test_state import ItemTestState


@dataclasses.dataclass(kw_only=True)
class InstructionBuild(BaseModel):
    """The Build of the commit a run pushed."""

    commit_sha: str

    failed: int

    id: UUID

    items: list[ItemTestState]
    """The items the instruction wrote, each with what the tests say."""

    passed: int

    skipped: int

    status: BuildStatus

    waiting: BuildWaiting | None = None
