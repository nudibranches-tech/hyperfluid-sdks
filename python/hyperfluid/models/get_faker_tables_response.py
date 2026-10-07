# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_table_overview import FakerTableOverview


@dataclasses.dataclass(kw_only=True)
class GetFakerTablesResponse(BaseModel):
    """The `GetFakerTablesResponse` object."""

    data: list[FakerTableOverview]
