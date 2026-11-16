# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_channel_state_dto import AiAgentChannelStateDto
    from .ai_agent_slack_channel_config import AiAgentSlackChannelConfig


@dataclasses.dataclass(kw_only=True)
class AiAgentSlackChannelView(BaseModel):
    """The `AiAgentSlackChannelView` object."""

    state: AiAgentChannelStateDto

    config: AiAgentSlackChannelConfig | None = None
