# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edge import Edge


@dataclasses.dataclass(kw_only=True)
class EdgeSpec(BaseModel):
    """The `EdgeSpec` object."""

    provides: list[Edge] | None = None

    stores_in: list[Edge] | None = None

    uses: list[Edge] | None = None
