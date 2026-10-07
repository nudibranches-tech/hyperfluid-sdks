# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WidgetLayout(BaseModel):
    """Position and size on the dashboard's 12-column grid."""

    h: int

    w: int

    x: int

    y: int
