# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshAirflowDagsResponse(BaseModel):
    """The accepted refresh request: `status.dagsRefresh.requestedAt` carries this same value once the
    refresh has started."""

    requested_at: str
