# this file is @generated
import typing as t

from ..serialization import StrEnum


class RegisterRoute(StrEnum):
    """Which side of the evidence an entry comes from."""

    REQUEST = "request"
    DIRECT = "direct"


RegisterRouteLiteral: t.TypeAlias = t.Literal["request", "direct"]
"""The values of :class:`RegisterRoute`, which arguments take as plain strings too."""
