# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_channel_state_dto import AiAgentChannelStateDto
    from .ai_agent_matrix_channel_config import AiAgentMatrixChannelConfig


@dataclasses.dataclass(kw_only=True)
class AiAgentMatrixChannelView(BaseModel):
    """The `AiAgentMatrixChannelView` object."""

    relogin_pending: bool
    """A re-login was requested and the bot has not reconnected since."""

    relogin_required: bool
    """The bot's session ended after its first device and logging in again needs
    a request: `POST …/channels/matrix/relogin`."""

    state: AiAgentChannelStateDto

    config: AiAgentMatrixChannelConfig | None = None
