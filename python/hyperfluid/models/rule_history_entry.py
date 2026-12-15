# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .rule_action import RuleAction
    from .rule_snapshot import RuleSnapshot


@dataclasses.dataclass(kw_only=True)
class RuleHistoryEntry(BaseModel):
    """One change of one rule: who, when, from what to what."""

    action: RuleAction

    at: datetime

    id: UUID

    rule_id: UUID

    version: int
    """The rule's version after the change; its last version on a delete."""

    after: RuleSnapshot | None = None

    before: RuleSnapshot | None = None

    by: UUID | None = None
    """Absent on a seeded rule."""
