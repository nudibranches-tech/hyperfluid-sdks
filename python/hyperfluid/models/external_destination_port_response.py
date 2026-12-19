# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExternalDestinationPortResponse(BaseModel):
    """One port a destination is reachable on."""

    port: int

    protocol: str
    """Always `TCP`."""
