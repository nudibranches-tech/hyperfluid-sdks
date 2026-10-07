# this file is @generated
import typing as t

from ..serialization import StrEnum


class ImportFileFormat(StrEnum):
    """The file format, as the API names it."""

    CSV = "csv"
    XLSX = "xlsx"
    XLSB = "xlsb"
    XLS = "xls"
    ODS = "ods"


ImportFileFormatLiteral: t.TypeAlias = t.Literal["csv", "xlsx", "xlsb", "xls", "ods"]
"""The values of :class:`ImportFileFormat`, which arguments take as plain strings too."""
