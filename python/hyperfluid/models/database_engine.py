# this file is @generated
import typing as t

from ..serialization import StrEnum


class DatabaseEngine(StrEnum):
    """The values of `DatabaseEngine`; others are kept as received."""

    SQLITE = "sqlite"
    POSTGRES = "postgres"


DatabaseEngineLiteral: t.TypeAlias = t.Literal["sqlite", "postgres"]
"""The values of :class:`DatabaseEngine`, which arguments take as plain strings too."""
