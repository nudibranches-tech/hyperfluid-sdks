# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .import_file_format import ImportFileFormat
    from .imported_column import ImportedColumn


@dataclasses.dataclass(kw_only=True)
class FileImportResult(BaseModel):
    """The `FileImportResult` object."""

    appended: bool
    """`true` if the rows were appended to a table that already existed."""

    columns: list[ImportedColumn]

    format: ImportFileFormat

    rows_imported: int

    schema_full_name: str
    """`catalog.schema` the table lives in."""

    table_name: str

    sheet: str | None = None
    """The sheet imported, for a workbook."""
