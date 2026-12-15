# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .file_column import FileColumn, FileColumnParam
    from .intake_format import IntakeFormat, IntakeFormatLiteral


@dataclasses.dataclass(kw_only=True)
class FileSummary(BaseModel):
    """What the Assistant is told about a file: never the file itself."""

    columns: list[FileColumn]

    file_name: str

    format: IntakeFormat

    row_count: int
    """Data rows, header excluded."""

    samples: list[list[str | None]]
    """The first rows, one value per column of `columns` (`null` for an empty cell)."""

    more_columns: int | None = None
    """Columns left out of `columns` (a sheet wider than [`COLUMNS_MAX`])."""

    sheet: str | None = None
    """The worksheet read, for a workbook (its first one)."""


class _FileSummaryParamRequired(t.TypedDict):
    columns: t.Sequence[FileColumn | FileColumnParam]

    file_name: str

    format: IntakeFormat | IntakeFormatLiteral

    row_count: int
    """Data rows, header excluded."""

    samples: list[list[str | None]]
    """The first rows, one value per column of `columns` (`null` for an empty cell)."""


class FileSummaryParam(_FileSummaryParamRequired, total=False):
    """The JSON of :class:`FileSummary` as a dict, keyed by its JSON names: methods take either."""

    more_columns: int
    """Columns left out of `columns` (a sheet wider than [`COLUMNS_MAX`])."""

    sheet: str | None
    """The worksheet read, for a workbook (its first one)."""
