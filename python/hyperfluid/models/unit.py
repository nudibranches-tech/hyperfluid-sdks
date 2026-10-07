# this file is @generated
import typing as t

from ..serialization import StrEnum


class Unit(StrEnum):
    """The values of `Unit`; others are kept as received."""

    CORES = "cores"
    BYTES = "bytes"
    BYTES_PER_SECOND = "bytes_per_second"
    PERCENT = "percent"
    SECONDS = "seconds"
    REQUESTS_PER_SECOND = "requests_per_second"
    TOKENS_PER_SECOND = "tokens_per_second"
    COUNT = "count"
    OPS_PER_SECOND = "ops_per_second"


UnitLiteral: t.TypeAlias = t.Literal[
    "cores",
    "bytes",
    "bytes_per_second",
    "percent",
    "seconds",
    "requests_per_second",
    "tokens_per_second",
    "count",
    "ops_per_second",
]
"""The values of :class:`Unit`, which arguments take as plain strings too."""
