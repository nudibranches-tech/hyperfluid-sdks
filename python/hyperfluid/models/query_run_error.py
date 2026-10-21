# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class QueryRunError(BaseModel):
    """Why a run failed: the status and message `POST /api/v1/tiny-query/execute`
    would have answered with."""

    message: str

    status: int
