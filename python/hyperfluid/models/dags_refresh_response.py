# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DagsRefreshResponse(BaseModel):
    """One on-demand DAG refresh. `requested_at` is the stamp of the request this
    verdict answers."""

    phase: str
    """`Running` | `Succeeded` | `Failed`."""

    requested_at: str

    completed_at: str | None = None
    """When the run ended (RFC 3339); absent while it runs."""

    message: str | None = None
    """What the run did, or why it failed (a trimmed tail of the error output)."""
