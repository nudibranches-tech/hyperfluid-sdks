# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KpiThreshold(BaseModel):
    """A colored KPI threshold (issue #2959): when the stat value crosses `at`,
    render it in `color`."""

    at: float

    color: str
    """"success" | "warning" | "danger"."""


class KpiThresholdParam(t.TypedDict):
    """The JSON of :class:`KpiThreshold` as a dict, keyed by its JSON names: methods take either."""

    at: float

    color: str
    """"success" | "warning" | "danger"."""
