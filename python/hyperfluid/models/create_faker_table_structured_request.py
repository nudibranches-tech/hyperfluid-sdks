# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_table_fields import FakerTableFields


@dataclasses.dataclass(kw_only=True)
class CreateFakerTableStructuredRequest(BaseModel):
    """The `CreateFakerTableStructuredRequest` object."""

    fields: list[FakerTableFields]

    table_name: str
