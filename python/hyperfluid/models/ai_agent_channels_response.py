# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_channel_limits_dto import AiAgentChannelLimitsDto
    from .ai_agent_discord_channel_view import AiAgentDiscordChannelView
    from .ai_agent_matrix_channel_view import AiAgentMatrixChannelView
    from .ai_agent_slack_channel_view import AiAgentSlackChannelView


@dataclasses.dataclass(kw_only=True)
class AiAgentChannelsResponse(BaseModel):
    """Every chat channel of an agent, what every channel route returns."""

    allow_platform_tools: bool
    """The chat channels may drive general `hfctl` (set through `PATCH` on the agent)."""

    discord: AiAgentDiscordChannelView

    matrix: AiAgentMatrixChannelView

    slack: AiAgentSlackChannelView

    channel_limits: AiAgentChannelLimitsDto | None = None
