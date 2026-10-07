# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_capability_response import AiAgentCapabilityResponse


@dataclasses.dataclass(kw_only=True)
class AiAgentCapabilitiesResponse(BaseModel):
    """The `AiAgentCapabilitiesResponse` object."""

    capabilities: list[AiAgentCapabilityResponse]
