# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SiteUsage(BaseModel):
    """Tokens and requests served by one site for one reason, in a window."""

    input_tokens: int

    output_tokens: int

    request_count: int

    route_reason: str | None = None
    """`home`, `overflow_saturated`, `overflow_unhealthy`, `constraint` or
    `fallback`. Absent like `site`."""

    site: str | None = None
    """The site's public alias. Absent: usage the gateway did not attribute to
    a site (federation off, or before it was turned on)."""
