# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EdgeActionBody(BaseModel):
    """Why the edge is cut or restored. Required: every change is accountable."""

    reason: str


class EdgeActionBodyParam(t.TypedDict):
    """The JSON of :class:`EdgeActionBody` as a dict, keyed by its JSON names: methods take either."""

    reason: str
