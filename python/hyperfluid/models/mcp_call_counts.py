# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class McpCallCounts(BaseModel):
    """Calls by how they ended. Refusals are in `calls`."""

    calls: int

    failed: int
    """The server returned an error, or could not be reached."""

    refused: int
    """Stopped by the gateway."""

    succeeded: int

    unknown: int
    """The tool may have run."""
