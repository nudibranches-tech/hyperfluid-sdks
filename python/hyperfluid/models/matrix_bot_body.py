# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .matrix_bot_preset import MatrixBotPreset, MatrixBotPresetLiteral


@dataclasses.dataclass(kw_only=True)
class MatrixBotBody(BaseModel):
    """The `MatrixBotBody` object."""

    name: str

    password_secret_id: UUID
    """Plaintext secret holding the bot account's password."""

    preset: MatrixBotPreset | MatrixBotPresetLiteral

    recovery_key_secret_id: UUID
    """Plaintext secret holding the recovery key the account showed at setup."""

    user_id: str
    """The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`."""

    allow_unencrypted_rooms: bool | None = None
    """Whether the bot may post into a room that is not end-to-end encrypted. Off unless set."""

    homeserver_url: str | None | Unset = UNSET
    """Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from
    the MXID."""


class _MatrixBotBodyParamRequired(t.TypedDict):
    name: str

    password_secret_id: UUID
    """Plaintext secret holding the bot account's password."""

    preset: MatrixBotPreset | MatrixBotPresetLiteral

    recovery_key_secret_id: UUID
    """Plaintext secret holding the recovery key the account showed at setup."""

    user_id: str
    """The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`."""


class MatrixBotBodyParam(_MatrixBotBodyParamRequired, total=False):
    """The JSON of :class:`MatrixBotBody` as a dict, keyed by its JSON names: methods take either."""

    allow_unencrypted_rooms: bool
    """Whether the bot may post into a room that is not end-to-end encrypted. Off unless set."""

    homeserver_url: str | None
    """Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from
    the MXID."""
