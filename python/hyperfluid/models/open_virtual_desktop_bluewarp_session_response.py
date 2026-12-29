# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bluewarp_grant import BluewarpGrant
    from .bluewarp_output import BluewarpOutput
    from .channels_summary import ChannelsSummary


@dataclasses.dataclass(kw_only=True)
class OpenVirtualDesktopBluewarpSessionResponse(BaseModel):
    """What a browser needs to open a Bluewarp session (build contract 1.9). No
    username, no password: the token is bound to the client's key and verified
    by the host. Sent with `Cache-Control: no-store`; its `Debug` never prints
    the token, the ticket or the relay URL (which carries the ticket)."""

    channels: ChannelsSummary

    expires_at: datetime

    grants: list[BluewarpGrant]

    host_certificate_hashes: list[str]
    """The certificate hashes the browser pins (lowercase hex)."""

    host_identity_sha256: str
    """Lowercase hex SHA-256 of the host identity certificate (the token's
    `hid`)."""

    lease_seconds: int
    """Renew before this many seconds pass, or the host ends the session."""

    output: BluewarpOutput

    relay_url: str
    """`https://<ticket>.<relay public host>:<port>/bw`."""

    session_expires_at: datetime
    """The session's hard end (the token's `send`)."""

    session_id: UUID

    ticket: str
    """The single-use relay ticket (26 characters)."""

    token: str
    """The `use: open` session token (compact JWS), valid until `expires_at`."""
