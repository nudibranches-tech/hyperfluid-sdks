# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assignee import Assignee
    from .next_step import NextStep
    from .resolved_approver import ResolvedApprover


@dataclasses.dataclass(kw_only=True)
class PortfolioWaiting(BaseModel):
    """What a product waits for: its next step whoever takes it."""

    approvers: list[ResolvedApprover]
    """On `review`: who gives each approval the catalog's rules still ask, each once."""

    step: NextStep

    who: list[Assignee]
    """Who must act (people and teams; the catalog's administrators are in `approvers`)."""

    since: datetime | None = None
    """Since when it waits; absent when nothing records it."""
