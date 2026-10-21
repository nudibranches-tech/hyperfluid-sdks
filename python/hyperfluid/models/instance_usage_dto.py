# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InstanceUsageDto(BaseModel):
    """The `InstanceUsageDto` object."""

    name: str

    restarts: int
    """Container restarts of this instance over the range."""

    cpu_millicores: float | None = None

    memory_mib: float | None = None
