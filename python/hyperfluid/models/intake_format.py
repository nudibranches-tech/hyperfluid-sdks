# this file is @generated
import typing as t

from ..serialization import StrEnum


class IntakeFormat(StrEnum):
    """The kind of file read."""

    CSV = "csv"
    XLSX = "xlsx"


IntakeFormatLiteral: t.TypeAlias = t.Literal["csv", "xlsx"]
"""The values of :class:`IntakeFormat`, which arguments take as plain strings too."""
