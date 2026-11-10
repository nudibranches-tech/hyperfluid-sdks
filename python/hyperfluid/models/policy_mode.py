# this file is @generated
import typing as t

from ..serialization import StrEnum


class PolicyMode(StrEnum):
    """The values of `PolicyMode`; others are kept as received."""

    AUDIT = "audit"
    WARN = "warn"
    ENFORCE = "enforce"


PolicyModeLiteral: t.TypeAlias = t.Literal["audit", "warn", "enforce"]
"""The values of :class:`PolicyMode`, which arguments take as plain strings too."""
