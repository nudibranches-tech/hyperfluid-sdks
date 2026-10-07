# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_field_type import FakerFieldType
    from .faker_table_template import FakerTableTemplate


@dataclasses.dataclass(kw_only=True)
class GetFakerFieldTypesResponse(BaseModel):
    """The `GetFakerFieldTypesResponse` object."""

    data: list[FakerFieldType]

    templates: list[FakerTableTemplate]
