# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiUsagePrincipalType(StrEnum):
    """Principal kinds the gateway attributes usage to."""

    API_KEY = "api_key"
    SERVICE_ACCOUNT = "service_account"
    USER = "user"
    PEER = "peer"
    UNKNOWN = "unknown"


AiUsagePrincipalTypeLiteral: t.TypeAlias = t.Literal[
    "api_key", "service_account", "user", "peer", "unknown"
]
"""The values of :class:`AiUsagePrincipalType`, which arguments take as plain strings too."""
