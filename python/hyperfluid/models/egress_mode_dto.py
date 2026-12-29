# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressModeDto(StrEnum):
    """The values of `EgressModeDto`; others are kept as received."""

    OFF = "Off"
    AUDIT = "Audit"
    ENFORCED = "Enforced"


EgressModeDtoLiteral: t.TypeAlias = t.Literal["Off", "Audit", "Enforced"]
"""The values of :class:`EgressModeDto`, which arguments take as plain strings too."""
