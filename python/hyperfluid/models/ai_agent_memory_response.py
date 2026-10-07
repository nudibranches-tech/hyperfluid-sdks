# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentMemoryResponse(BaseModel):
    """Whether this agent has its conversation memory, as the POD reports it.

    Deliberately not read from `AiAgent.status.sessions`, which the operator
    publishes: that says what the platform provisioned and mounted, this says
    whether the pod can use it, and the two have been measured disagreeing in both
    directions — a Ready database and role no pod could reach, and unreadable
    credentials on pods that were connected and remembering fine. The console asks
    the pod, because the pod is the only one that knows.
    `Default` is "no memory reported", which is what an agent pod from before this
    block existed means — see `RuntimeStats::sessions`."""

    configured: bool | None = None
    """Whether a conversation database was configured for this agent at all.

    Separate from `connected` so the console can tell "this harbour has no
    conversation database, as configured" from "it has one and this agent cannot
    reach it". With one flag, an agent that was never given a database would read
    as broken forever.

    `serde(default)` so a console talking to an agent from before this field
    existed — mid-rollout — reads false instead of failing the whole response."""

    connected: bool | None = None
    """Whether it is connected right now. `true` means this agent remembers the
    conversation it is in."""
