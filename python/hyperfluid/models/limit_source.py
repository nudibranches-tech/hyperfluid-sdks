# this file is @generated
import typing as t

from ..serialization import StrEnum


class LimitSource(StrEnum):
    """Who is the reason a limit has its value: what the platform sells (the plan,
    or a cap its operators set) or what the organization chose for itself."""

    CONTRACT = "contract"
    ORGANIZATION = "organization"


LimitSourceLiteral: t.TypeAlias = t.Literal["contract", "organization"]
"""The values of :class:`LimitSource`, which arguments take as plain strings too."""
