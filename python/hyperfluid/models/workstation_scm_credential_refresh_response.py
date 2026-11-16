# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationScmCredentialRefreshResponse(BaseModel):
    """The `WorkstationScmCredentialRefreshResponse` object."""

    requested_at: datetime
