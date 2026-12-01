# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OpenVirtualDesktopSessionResponse(BaseModel):
    """What a browser needs to open a desktop: the one-session credential and a
    60-second token. Sent with `Cache-Control: no-store`; its `Debug` never
    prints the token or the password."""

    clipboard: bool

    destination: str
    """`<ClusterIP>:3389`: informational, the gateway takes the destination
    from the token."""

    expires_at: datetime

    file_transfer: bool

    gateway_url: str
    """`wss://<host>/jet/rdp`, where the browser connects."""

    password: str
    """The one-session guest password (ADR-0078 D5)."""

    session_expires_at: datetime
    """The latest instant the gateway keeps the session (`jet_ttl`)."""

    session_id: UUID

    token: str
    """The association token. Valid for `token_ttl_secs` (60 s) plus the
    gateway's clock leeway."""

    username: str
    """The guest account to log in as."""
