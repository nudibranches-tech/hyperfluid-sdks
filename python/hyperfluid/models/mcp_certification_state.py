# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpCertificationState(StrEnum):
    """The values of `McpCertificationState`; others are kept as received."""

    VALID = "valid"
    ENDS_SOON = "ends_soon"
    EXPIRED = "expired"


McpCertificationStateLiteral: t.TypeAlias = t.Literal["valid", "ends_soon", "expired"]
"""The values of :class:`McpCertificationState`, which arguments take as plain strings too."""
