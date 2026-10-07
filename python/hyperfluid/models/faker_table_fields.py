# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .faker_table_field_options import FakerTableFieldOptions


@dataclasses.dataclass(kw_only=True)
class FakerTableFields(BaseModel):
    """The `FakerTableFields` object."""

    field_type: str

    name: str

    generator: str | None | Unset = UNSET

    options: FakerTableFieldOptions | None | Unset = UNSET
