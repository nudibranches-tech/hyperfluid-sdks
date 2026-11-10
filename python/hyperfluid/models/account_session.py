# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccountSession(BaseModel):
    """A signed-in session of the caller."""

    clients: list[str]
    """Client ids the session holds tokens for."""

    current: bool
    """The session the request was made from."""

    id: str

    last_access_at: datetime

    started_at: datetime

    ip_address: str | None = None
