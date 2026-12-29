# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .session_shared_with import SessionSharedWith


@dataclasses.dataclass(kw_only=True)
class ConnectedAppSession(BaseModel):
    """One of the caller's sessions an app is signed in through."""

    current: bool
    """The session the request was made from."""

    id: str

    last_access_at: datetime

    started_at: datetime

    ip_address: str | None = None

    shared_with: SessionSharedWith | None = None
