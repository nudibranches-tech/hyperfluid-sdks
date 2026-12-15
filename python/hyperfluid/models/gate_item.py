# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .gate_approver import GateApprover
    from .needed_approval import NeededApproval


@dataclasses.dataclass(kw_only=True)
class GateItem(BaseModel):
    """One approval a version needs, with the approvals that answer it."""

    approved_by: list[GateApprover]
    """The approvals that count, oldest first."""

    met: bool

    needed: NeededApproval
