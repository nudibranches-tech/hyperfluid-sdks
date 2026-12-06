# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .direct_access_change_response import DirectAccessChangeResponse


@dataclasses.dataclass(kw_only=True)
class DirectAccessChangePage(BaseModel):
    """One page of the direct changes, newest first."""

    changes: list[DirectAccessChangeResponse]

    unacknowledged: int
    """Changes nobody acknowledged yet, over every page."""

    next_cursor: str | None = None
