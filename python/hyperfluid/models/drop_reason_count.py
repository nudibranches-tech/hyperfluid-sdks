# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DropReasonCount(BaseModel):
    """How many flows were dropped for one reason."""

    flows: int

    policy_denied: bool
    """The reason is a policy denial: the drop a missing link causes."""

    reason: str
    """The reason as the network layer names it. A client translates the ones it knows and shows
    the raw value otherwise."""

    last_seen: datetime | None = None
    """The end of the last window with a drop of this reason."""
