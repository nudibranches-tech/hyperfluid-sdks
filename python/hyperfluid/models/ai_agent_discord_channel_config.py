# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentDiscordChannelConfig(BaseModel):
    """The Discord channel: an application bot token, no privileged intent."""

    allowed_channels: list[str] | None = None
    """Channel ids the bot answers in; a thread counts when its parent is listed."""

    allowed_guilds: list[str] | None = None
    """Guild (server) ids, digits. Required and non-empty: the bot leaves every
    other server."""

    allowed_users: list[str] | None = None
    """User ids the bot answers."""

    bot_token_secret_id: UUID | None = None
    """Id of a `plaintext` secret holding the bot token. Required."""

    direct_messages: bool | None = None
    """Answer direct messages; takes effect only with `allowed_users`. Absent: off."""


class AiAgentDiscordChannelConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`AiAgentDiscordChannelConfig` as a dict, keyed by its JSON names: methods take either."""

    allowed_channels: list[str]
    """Channel ids the bot answers in; a thread counts when its parent is listed."""

    allowed_guilds: list[str]
    """Guild (server) ids, digits. Required and non-empty: the bot leaves every
    other server."""

    allowed_users: list[str]
    """User ids the bot answers."""

    bot_token_secret_id: UUID | None
    """Id of a `plaintext` secret holding the bot token. Required."""

    direct_messages: bool | None
    """Answer direct messages; takes effect only with `allowed_users`. Absent: off."""
