# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WidenWindowRequest(BaseModel):
    """Raise the window the tools may read for the next turn."""

    hours: int
    """1 to 24."""


class WidenWindowRequestParam(t.TypedDict):
    """The JSON of :class:`WidenWindowRequest` as a dict, keyed by its JSON names: methods take either."""

    hours: int
    """1 to 24."""
