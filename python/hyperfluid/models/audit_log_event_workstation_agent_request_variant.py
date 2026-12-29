# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_agent_request_log import WorkstationAgentRequestLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventWorkstationAgentRequestVariant(BaseModel):
    """A request a user made of the agent inside a dev workstation, recorded
    because the organization is in workstation audit mode."""

    data: WorkstationAgentRequestLog

    type: t.Literal["workstation_agent_request"] = "workstation_agent_request"
