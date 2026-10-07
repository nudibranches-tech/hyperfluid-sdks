# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostTimeseriesPointDto(BaseModel):
    """The `BifrostTimeseriesPointDto` object."""

    protocol: str

    ts: int

    value: float
