# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartSubagentReportVariant(BaseModel):
    """What a sub-agent reported back at the end of a round of work."""

    agent: str
    """The agent that ran, e.g. `Explore`."""

    description: str
    """The few words the task was given."""

    kind: t.Literal["subagent_report"] = "subagent_report"

    status: str
    """completed | error | cancelled"""

    subagent_id: str
    """The agent session it worked in."""

    text: str
    """Its answer (markdown) or why it failed; empty when it said nothing."""

    duration_ms: int | None = None
    """How long it took since it was asked, in milliseconds."""

    id: str | None = None
    """Id of the engine's message."""
