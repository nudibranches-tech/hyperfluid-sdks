# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_checkpoint_counts_dto import FlinkCheckpointCountsDto
    from .flink_checkpoint_dto import FlinkCheckpointDto


@dataclasses.dataclass(kw_only=True)
class FlinkCheckpointsResponse(BaseModel):
    """The `FlinkCheckpointsResponse` object."""

    counts: FlinkCheckpointCountsDto

    history: list[FlinkCheckpointDto]
    """Flink's own history, most recent first, at most 50 entries."""

    latest_completed: FlinkCheckpointDto | None = None

    latest_failed: FlinkCheckpointDto | None = None

    latest_savepoint: FlinkCheckpointDto | None = None
