# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_schema_overview import FakerSchemaOverview


@dataclasses.dataclass(kw_only=True)
class GetFakerSchemaResponse(BaseModel):
    """The `GetFakerSchemaResponse` object."""

    data: list[FakerSchemaOverview]
