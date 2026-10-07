# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .hf_table import HfTable


@dataclasses.dataclass(kw_only=True)
class TrinoSchema(BaseModel):
    """The `TrinoSchema` object."""

    schema_name: str

    tables: list[HfTable]
