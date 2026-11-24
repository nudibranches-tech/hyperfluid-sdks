# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamPrincipalKind(StrEnum):
    """The values of `RedTeamPrincipalKind`; others are kept as received."""

    USER = "user"
    SERVICE_ACCOUNT = "service_account"


RedTeamPrincipalKindLiteral: t.TypeAlias = t.Literal["user", "service_account"]
"""The values of :class:`RedTeamPrincipalKind`, which arguments take as plain strings too."""
