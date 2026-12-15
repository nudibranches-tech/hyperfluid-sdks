# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .waiting_kind import WaitingKind


@dataclasses.dataclass(kw_only=True)
class BuildWaiting(BaseModel):
    """A Build waiting for a runner: why, in the scheduler's or the runner's own words, and since when."""

    kind: WaitingKind

    since: datetime
    """When the Build was asked of the build repository."""

    detail: str | None = None
    """"0/3 nodes: Insufficient memory", "0/1 runner pod(s) ready", "1 of 1 runners online"."""

    runner: str | None = None
    """The runner the detail is about."""
