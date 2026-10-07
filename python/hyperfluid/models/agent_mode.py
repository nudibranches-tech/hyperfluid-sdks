# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AgentMode(BaseModel):
    """An opencode agent/mode the user can switch between (Build, Plan, ...). The
    chat toolbar renders one toggle per primary agent."""

    description: str
    """One-line description from opencode."""

    mode: str
    """"primary" (user-launchable) or "subagent" (callable by others)."""

    name: str
    """opencode agent name (e.g. "build", "plan")."""
