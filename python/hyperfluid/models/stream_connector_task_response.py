# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StreamConnectorTaskResponse(BaseModel):
    """The `StreamConnectorTaskResponse` object."""

    id: int

    state: str

    trace: str | None = None
    """The failure trace, redacted by the platform. Null unless the caller holds
    `stream_connector:operate`."""

    worker_id: str | None = None
