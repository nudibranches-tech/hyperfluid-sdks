# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_table_fields import FakerTableFields


@dataclasses.dataclass(kw_only=True)
class UpdateFakerTableRequest(BaseModel):
    """The `UpdateFakerTableRequest` object."""

    fields: list[FakerTableFields]
