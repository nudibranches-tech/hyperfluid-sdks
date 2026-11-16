# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentSlackChannelConfig(BaseModel):
    """The Slack channel: a per-agent Slack app in Socket Mode, created from
    `GET …/channels/slack/manifest`."""

    allowed_channels: list[str] | None = None
    """Channel ids (`C…`, `G…`) the bot answers in."""

    allowed_users: list[str] | None = None
    """User ids (`U…`, `W…`) the bot answers."""

    app_token_secret_id: UUID | None = None
    """Id of a `plaintext` secret holding the app-level token (`xapp-…`, scope
    `connections:write`). Required."""

    bot_token_secret_id: UUID | None = None
    """Id of a `plaintext` secret holding the bot token (`xoxb-…`). Required."""

    direct_messages: bool | None = None
    """Answer direct messages; takes effect only with `allowed_users`. Absent: off."""

    team_id: str | None = None
    """The workspace id (`T0123…`). Required: every other workspace is dropped."""


class AiAgentSlackChannelConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`AiAgentSlackChannelConfig` as a dict, keyed by its JSON names: methods take either."""

    allowed_channels: list[str]
    """Channel ids (`C…`, `G…`) the bot answers in."""

    allowed_users: list[str]
    """User ids (`U…`, `W…`) the bot answers."""

    app_token_secret_id: UUID | None
    """Id of a `plaintext` secret holding the app-level token (`xapp-…`, scope
    `connections:write`). Required."""

    bot_token_secret_id: UUID | None
    """Id of a `plaintext` secret holding the bot token (`xoxb-…`). Required."""

    direct_messages: bool | None
    """Answer direct messages; takes effect only with `allowed_users`. Absent: off."""

    team_id: str | None
    """The workspace id (`T0123…`). Required: every other workspace is dropped."""
