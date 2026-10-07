# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TableColumnResponse(BaseModel):
    """The `TableColumnResponse` object."""

    data_type: str

    name: str
