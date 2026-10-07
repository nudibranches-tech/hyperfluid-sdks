# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .imported_column import ImportedColumn


@dataclasses.dataclass(kw_only=True)
class SheetPreview(BaseModel):
    """The `SheetPreview` object."""

    columns: list[ImportedColumn]
    """The columns the table would get."""

    rows: list[list[str | None]]
    """The first data rows, one value per column, as displayed text."""

    total_rows: int
    """Data rows in total."""

    error: str | None = None
    """Why this sheet cannot be imported (empty, header row out of range…).
    The other fields are empty when set."""

    first_row: int | None = None
    """1-based rows spanned by the sheet: the valid values of `header_row`."""

    header_row: int | None = None
    """1-based row number of the header, detected or as sent."""

    last_row: int | None = None

    name: str | None = None
    """The sheet name; `null` for a CSV."""
