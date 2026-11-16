# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matrix_auto_join_dto import MatrixAutoJoinDto, MatrixAutoJoinDtoLiteral
    from .matrix_preset_dto import MatrixPresetDto, MatrixPresetDtoLiteral
    from .matrix_unencrypted_rooms_dto import (
        MatrixUnencryptedRoomsDto,
        MatrixUnencryptedRoomsDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class AiAgentMatrixChannelConfig(BaseModel):
    """The Matrix / Tchap channel. The same document is sent to set the channel and
    returned when it is read, so a client can round-trip it. An unset option is the
    gateway's default and is never stored; an empty list does not restrict."""

    allow_external_inference: bool | None = None
    """Lets a Tchap bot hand decrypted messages to a model outside the cluster."""

    allowed_rooms: list[str] | None = None
    """Room ids (`!opaque:server.name`) the bot answers in."""

    allowed_users: list[str] | None = None
    """MXID globs (`*`, `?`) of the people the bot answers."""

    auto_join: MatrixAutoJoinDto | None = None

    direct_messages: bool | None = None
    """Answer direct messages; needs a non-empty `allowed_users`. Absent: `true`
    with an `allowed_users`, else off."""

    extra_auth_hosts: list[str] | None = None
    """Extra MAS hosts, for the gateway's `.well-known` check."""

    homeserver_url: str | None = None
    """Client-server API base URL, `https://`. Required with `generic`; refused with
    `tchap`, whose homeserver is `https://matrix.<server name>` of the MXID, a
    server under `tchap.gouv.fr`."""

    password_secret_id: UUID | None = None
    """Id of a `plaintext` Passe Partout secret of this organization holding the
    bot's password. Required. Used only while the bot has no device."""

    preset: MatrixPresetDto | None = None

    recovery_key_secret_id: UUID | None = None
    """Id of a `plaintext` secret holding the recovery key Tchap web showed at
    account setup. Required. Used only while the bot has no device."""

    unencrypted_rooms: MatrixUnencryptedRoomsDto | None = None

    user_id: str | None = None
    """The bot's MXID (`@localpart:server.name`). Required."""


class AiAgentMatrixChannelConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`AiAgentMatrixChannelConfig` as a dict, keyed by its JSON names: methods take either."""

    allow_external_inference: bool | None
    """Lets a Tchap bot hand decrypted messages to a model outside the cluster."""

    allowed_rooms: list[str]
    """Room ids (`!opaque:server.name`) the bot answers in."""

    allowed_users: list[str]
    """MXID globs (`*`, `?`) of the people the bot answers."""

    auto_join: MatrixAutoJoinDto | MatrixAutoJoinDtoLiteral | None

    direct_messages: bool | None
    """Answer direct messages; needs a non-empty `allowed_users`. Absent: `true`
    with an `allowed_users`, else off."""

    extra_auth_hosts: list[str]
    """Extra MAS hosts, for the gateway's `.well-known` check."""

    homeserver_url: str | None
    """Client-server API base URL, `https://`. Required with `generic`; refused with
    `tchap`, whose homeserver is `https://matrix.<server name>` of the MXID, a
    server under `tchap.gouv.fr`."""

    password_secret_id: UUID | None
    """Id of a `plaintext` Passe Partout secret of this organization holding the
    bot's password. Required. Used only while the bot has no device."""

    preset: MatrixPresetDto | MatrixPresetDtoLiteral | None

    recovery_key_secret_id: UUID | None
    """Id of a `plaintext` secret holding the recovery key Tchap web showed at
    account setup. Required. Used only while the bot has no device."""

    unencrypted_rooms: (
        MatrixUnencryptedRoomsDto | MatrixUnencryptedRoomsDtoLiteral | None
    )

    user_id: str | None
    """The bot's MXID (`@localpart:server.name`). Required."""
