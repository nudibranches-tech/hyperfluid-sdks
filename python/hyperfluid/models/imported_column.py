# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .import_column_type import ImportColumnType


@dataclasses.dataclass(kw_only=True)
class ImportedColumn(BaseModel):
    """The `ImportedColumn` object."""

    data_type: ImportColumnType

    name: str
    """The column name in the table."""

    source_name: str
    """The header as it reads in the file."""
