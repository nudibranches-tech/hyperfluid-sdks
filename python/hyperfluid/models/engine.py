# this file is @generated
import typing as t

from ..serialization import StrEnum


class Engine(StrEnum):
    """The values of `Engine`; others are kept as received."""

    POSTGRESQL = "postgresql"
    POSTGIS = "postgis"
    TIMESCALEDB = "timescaledb"


EngineLiteral: t.TypeAlias = t.Literal["postgresql", "postgis", "timescaledb"]
"""The values of :class:`Engine`, which arguments take as plain strings too."""
