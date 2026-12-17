# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshAirflowDagsResponse(BaseModel):
    """The request the operator will answer: `status.dagsRefresh.requestedAt` of
    the CRD read carries this same value once the run has started."""

    requested_at: str
