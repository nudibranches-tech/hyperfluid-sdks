# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assignee import Assignee
    from .blocker import Blocker
    from .next_step import NextStep


@dataclasses.dataclass(kw_only=True)
class YggNextAction(BaseModel):
    """The one thing a Change waits for now. `YggNextAction` in the API: the log investigation agent
    has a `NextAction` of its own."""

    step: NextStep

    who: list[Assignee]
    """Who must act; empty while the platform works (a Build, a Preview deploying)."""

    blocked_by: list[Blocker] | None = None
