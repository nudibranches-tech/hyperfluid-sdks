# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_channel_state_dto import AiAgentChannelStateDto
    from .ai_agent_discord_channel_config import AiAgentDiscordChannelConfig


@dataclasses.dataclass(kw_only=True)
class AiAgentDiscordChannelView(BaseModel):
    """The `AiAgentDiscordChannelView` object."""

    state: AiAgentChannelStateDto

    config: AiAgentDiscordChannelConfig | None = None
