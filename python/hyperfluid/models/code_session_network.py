# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_always_allowed_dto import CodeAlwaysAllowedDto
    from .code_blocked_destination import CodeBlockedDestination
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class CodeSessionNetwork(BaseModel):
    """The sandbox's network: the egress lists its profile attaches, what the
    platform resolved for them, and what was refused."""

    always_allowed: list[CodeAlwaysAllowedDto]

    blocked: list[CodeBlockedDestination]
    """Refused destinations over the last `window_secs`, most recent first."""

    blocked_available: bool
    """`false` when flow visibility is off or did not answer: `blocked` is then empty without
    meaning nothing was refused."""

    lists: list[str]
    """The egress lists of the environment the session's profile attaches."""

    window_secs: int

    egress: WorkloadEgressStatus | None = None
