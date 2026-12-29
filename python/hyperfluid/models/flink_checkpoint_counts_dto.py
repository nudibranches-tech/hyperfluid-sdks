# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkCheckpointCountsDto(BaseModel):
    """The `FlinkCheckpointCountsDto` object."""

    completed: int

    failed: int

    in_progress: int

    restored: int

    total: int
