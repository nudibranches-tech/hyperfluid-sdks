# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressMode(StrEnum):
    """`Off` restricts nothing; `Audit` blocks nothing and reports what would be
    dropped; `Enforced` closes everything outside the cluster except resolved rules."""

    OFF = "Off"
    AUDIT = "Audit"
    ENFORCED = "Enforced"


EgressModeLiteral: t.TypeAlias = t.Literal["Off", "Audit", "Enforced"]
"""The values of :class:`EgressMode`, which arguments take as plain strings too."""
