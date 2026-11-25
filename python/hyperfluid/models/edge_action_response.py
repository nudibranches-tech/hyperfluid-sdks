# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edge_cut import EdgeCut


@dataclasses.dataclass(kw_only=True)
class EdgeActionResponse(BaseModel):
    """The `EdgeActionResponse` object."""

    edge_id: UUID

    cut: EdgeCut | None = None
