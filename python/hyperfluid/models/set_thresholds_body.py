# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetThresholdsBody(BaseModel):
    """The `SetThresholdsBody` object."""

    critical_pct: int

    warning_pct: int


class SetThresholdsBodyParam(t.TypedDict):
    """The JSON of :class:`SetThresholdsBody` as a dict, keyed by its JSON names: methods take either."""

    critical_pct: int

    warning_pct: int
