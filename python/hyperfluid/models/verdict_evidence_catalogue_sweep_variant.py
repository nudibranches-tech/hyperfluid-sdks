# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VerdictEvidenceCatalogueSweepVariant(BaseModel):
    """The `VerdictEvidenceCatalogueSweepVariant` object."""

    baseline: float
    """Mean distinct tables per ten-minute window over the previous seven
    days (0 when the account has no history)."""

    distinct_tables: int
    """Distinct tables touched inside the window."""

    rule: t.Literal["catalogue_sweep"] = "catalogue_sweep"

    threshold: int
    """`max(sweep_floor, ceil(sweep_factor × baseline))`."""

    window_end: datetime

    window_start: datetime
