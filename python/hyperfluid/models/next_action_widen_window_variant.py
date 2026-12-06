# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextActionWidenWindowVariant(BaseModel):
    """The `NextActionWidenWindowVariant` object."""

    hours: int

    kind: t.Literal["widen_window"] = "widen_window"
