# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_kind import ChangeKind
    from .change_status import ChangeStatus
    from .ygg_next_action import YggNextAction


@dataclasses.dataclass(kw_only=True)
class ChangeSummary(BaseModel):
    """A Change in a line, with its next action."""

    id: UUID

    kind: ChangeKind

    next: YggNextAction

    number: int

    status: ChangeStatus

    title: str
