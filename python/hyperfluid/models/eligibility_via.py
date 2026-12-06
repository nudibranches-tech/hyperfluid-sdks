# this file is @generated
import typing as t

from ..serialization import StrEnum


class EligibilityVia(StrEnum):
    """The values of `EligibilityVia`; others are kept as received."""

    ROLE = "role"
    GROUP = "group"
    DIRECT = "direct"


EligibilityViaLiteral: t.TypeAlias = t.Literal["role", "group", "direct"]
"""The values of :class:`EligibilityVia`, which arguments take as plain strings too."""
