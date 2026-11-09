# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WidgetLayout(BaseModel):
    """Position and size on the dashboard's 12-column grid."""

    h: int

    w: int

    x: int

    y: int


class WidgetLayoutParam(t.TypedDict):
    """The JSON of :class:`WidgetLayout` as a dict, keyed by its JSON names: methods take either."""

    h: int

    w: int

    x: int

    y: int
