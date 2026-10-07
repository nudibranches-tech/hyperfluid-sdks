# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetThresholdsBody(BaseModel):
    """The `SetThresholdsBody` object."""

    critical_pct: int

    warning_pct: int
