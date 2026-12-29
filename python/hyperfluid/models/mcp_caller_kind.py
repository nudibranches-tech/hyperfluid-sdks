# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpCallerKind(StrEnum):
    """The values of `McpCallerKind`; others are kept as received."""

    API_KEY = "api_key"
    SERVICE_ACCOUNT = "service_account"


McpCallerKindLiteral: t.TypeAlias = t.Literal["api_key", "service_account"]
"""The values of :class:`McpCallerKind`, which arguments take as plain strings too."""
