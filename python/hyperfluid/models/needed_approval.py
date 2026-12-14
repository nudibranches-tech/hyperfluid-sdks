# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approver import Approver
    from .fact_held import FactHeld
    from .resolved_approver import ResolvedApprover


@dataclasses.dataclass(kw_only=True)
class NeededApproval(BaseModel):
    """An approval a version needs: the rule that asks for it (at the version it was in), who, and why."""

    approver: Approver

    fact: FactHeld

    reason: str

    rule_id: UUID

    rule_version: int

    basis_version: int | None = None
    """The oldest version of the rule an approval may have been given under and still count: the
    rule's condition and approver have not changed since."""

    resolved: ResolvedApprover | None = None
