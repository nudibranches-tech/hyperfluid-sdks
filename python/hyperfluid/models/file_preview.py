# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .import_file_format import ImportFileFormat
    from .sheet_preview import SheetPreview


@dataclasses.dataclass(kw_only=True)
class FilePreview(BaseModel):
    """The `FilePreview` object."""

    format: ImportFileFormat

    sheets: list[SheetPreview]
    """One entry per worksheet, in workbook order; a single entry, with no
    name, for a CSV."""

    separator: str | None = None
    """CSV only: the delimiter used — the one sent, or the one guessed."""
