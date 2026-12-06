# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .next_action import NextAction
    from .ruled_out import RuledOut


@dataclasses.dataclass(kw_only=True)
class LogInvestigationResultInconclusiveVariant(BaseModel):
    """The `LogInvestigationResultInconclusiveVariant` object."""

    next: list[NextAction]

    not_covered: list[str]
    """0 to 4 entries, at most 160 characters each."""

    outcome: t.Literal["inconclusive"] = "inconclusive"

    ruled_out: list[RuledOut]
    """0 to 8 entries."""

    summary: str
    """At most 600 characters."""
