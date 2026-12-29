# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlinkSavepointFormatDto(StrEnum):
    """`canonical` is portable across Flink versions, `native` is faster and version-bound."""

    CANONICAL = "canonical"
    NATIVE = "native"


FlinkSavepointFormatDtoLiteral: t.TypeAlias = t.Literal["canonical", "native"]
"""The values of :class:`FlinkSavepointFormatDto`, which arguments take as plain strings too."""
