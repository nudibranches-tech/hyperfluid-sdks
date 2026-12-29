# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class McpEffectiveLimits(BaseModel):
    """The limits that apply, every field set."""

    argument_bytes: int

    call_duration_seconds: int

    in_flight_per_key: int

    in_flight_per_organization: int

    in_flight_per_server: int
    """Calls at once on this server for one organization."""

    result_bytes: int
