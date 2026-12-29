# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlinkSavepointTriggerDto(StrEnum):
    """The values of `FlinkSavepointTriggerDto`; others are kept as received."""

    MANUAL = "manual"
    PERIODIC = "periodic"
    UPGRADE = "upgrade"


FlinkSavepointTriggerDtoLiteral: t.TypeAlias = t.Literal[
    "manual", "periodic", "upgrade"
]
"""The values of :class:`FlinkSavepointTriggerDto`, which arguments take as plain strings too."""
