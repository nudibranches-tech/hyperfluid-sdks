# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkCheckpointDto(BaseModel):
    """The `FlinkCheckpointDto` object."""

    id: int

    is_savepoint: bool

    status: str

    end_to_end_duration_ms: int | None = None

    external_path: str | None = None

    latest_ack_time: datetime | None = None

    state_size_bytes: int | None = None

    trigger_time: datetime | None = None
