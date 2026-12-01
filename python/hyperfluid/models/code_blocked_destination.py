# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeBlockedDestination(BaseModel):
    """A destination the sandbox's egress policy refused."""

    count: int

    destination: str
    """A host name when DNS revealed it, else an address or a Cilium
    identity."""

    last_seen: datetime

    port: int | None = None
