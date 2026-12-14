# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .wake_wait import WakeWait


@dataclasses.dataclass(kw_only=True)
class AppWake(BaseModel):
    """One attempt to wake an app: whether it serves, and if not, what the attempt met."""

    awake: bool
    """The app answered with something other than a 5xx: open it now."""

    status: int | None = None
    """The status of the answer, absent when none came."""

    url: str | None = None
    """The address that was knocked on."""

    waiting: WakeWait | None = None
