# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_channel_phase_dto import AiAgentChannelPhaseDto


@dataclasses.dataclass(kw_only=True)
class AiAgentChannelStateDto(BaseModel):
    """One channel's state: `configured` is the block present AND its interface
    listed; the rest is `status.channels.<channel>` as the operator stored it."""

    configured: bool

    settled: bool
    """The state below answers the agent's current spec: the operator has
    reconciled it, and the channel gateway runs the configuration rendered for
    it (or the operator decided this channel's state itself, e.g. refused it).
    Until then `phase` may describe the configuration from before the last
    write. Wait for this, then read `phase`."""

    device_id: str | None = None
    """Matrix only: the device the bot lives on."""

    identity: str | None = None
    """The bot's identity on the network (MXID, `<bot user>@<team>`…), once known."""

    last_event_at: datetime | None = None

    message: str | None = None

    phase: AiAgentChannelPhaseDto | None = None
