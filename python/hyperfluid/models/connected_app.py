# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .connected_app_id import ConnectedAppId
    from .connected_app_session import ConnectedAppSession


@dataclasses.dataclass(kw_only=True)
class ConnectedApp(BaseModel):
    """An app signed in as the caller, or that they approved."""

    id: ConnectedAppId

    sessions: list[ConnectedAppSession]
    """Most recently used first. Empty for an app that is approved but signed
    in nowhere: its next sign-in does not ask for approval."""

    approved_at: datetime | None = None
    """When the caller approved the app, if they did."""
