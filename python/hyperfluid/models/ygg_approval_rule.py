# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approver import Approver
    from .ygg_rule_condition import YggRuleCondition


@dataclasses.dataclass(kw_only=True)
class YggApprovalRule(BaseModel):
    """A rule of a catalog, as stored. Named `YggApprovalRule` in the API: the access requests' own
    `ApprovalRule` is another schema of the console."""

    approver: Approver

    basis_version: int
    """The oldest version of the rule with its current condition and approver: an approval given
    under any version from it on still counts (switching a rule off and on voids nothing)."""

    created_at: datetime

    enabled: bool

    id: UUID

    reason: str
    """One sentence the requester and the approver read ("Apps reachable from outside are checked
    by IT")."""

    seeded: bool
    """Seeded by the platform with the catalog's defaults, not written by a person."""

    updated_at: datetime

    version: int
    """Starts at 1, one more on every save that changes when it fires, who approves or whether it
    is on (a new reason moves no version): an approval records the version of the rule that
    asked for it."""

    when: YggRuleCondition

    created_by: UUID | None = None

    updated_by: UUID | None = None
