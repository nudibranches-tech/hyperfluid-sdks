# this file is @generated
import typing as t

from ..serialization import StrEnum


class MfaMode(StrEnum):
    """The values of `MfaMode`; others are kept as received."""

    OFF = "Off"
    OPTIONAL = "Optional"
    REQUIRED = "Required"


MfaModeLiteral: t.TypeAlias = t.Literal["Off", "Optional", "Required"]
"""The values of :class:`MfaMode`, which arguments take as plain strings too."""
