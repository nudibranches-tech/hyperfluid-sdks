# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .temporary_password_state import TemporaryPasswordState
    from .temporary_password_unavailable_reason import (
        TemporaryPasswordUnavailableReason,
    )


@dataclasses.dataclass(kw_only=True)
class TemporaryPasswordInfo(BaseModel):
    """The caller's temporary password for one database. The password itself is
    known to the client that generated it, and to nobody else."""

    available: bool
    """Whether one can be asked for: `false` comes with a reason."""

    max_minutes: int
    """The longest one may last, in minutes (0: none)."""

    state: TemporaryPasswordState

    expires_at: datetime | None = None
    """When it ends, or ended, by itself."""

    password_id: UUID | None = None
    """The `password_id` it was asked for with: a client that made one can tell
    that another one took its place."""

    unavailable_reason: TemporaryPasswordUnavailableReason | None = None
