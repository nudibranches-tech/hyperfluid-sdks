# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkJobTasksDto(BaseModel):
    """The `FlinkJobTasksDto` object."""

    canceled: int

    failed: int

    finished: int

    running: int

    total: int
