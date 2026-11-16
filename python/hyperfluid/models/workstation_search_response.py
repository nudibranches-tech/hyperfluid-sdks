# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_search_match import WorkstationSearchMatch


@dataclasses.dataclass(kw_only=True)
class WorkstationSearchResponse(BaseModel):
    """The matches of one clone."""

    matches: list[WorkstationSearchMatch]

    repo: str
    """The clone dir the paths are relative to."""

    timed_out: bool
    """The search ran out of time (10 s): `matches` is what it found so far."""

    truncated: bool
    """There were more matches than `limit`, or than the answer could hold."""
