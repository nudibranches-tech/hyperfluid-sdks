# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpServerState(StrEnum):
    """The values of `McpServerState`; others are kept as received."""

    READY = "ready"
    SUSPENDED = "suspended"
    CREDENTIAL_MISSING = "credential_missing"
    ADDRESS_CHANGED = "address_changed"
    NO_TOOL_ENABLED = "no_tool_enabled"
    PLATFORM_NOT_READY = "platform_not_ready"
    NO_LONGER_OFFERED = "no_longer_offered"
    PENDING = "pending"
    DELETING = "deleting"
    INVALID = "invalid"


McpServerStateLiteral: t.TypeAlias = t.Literal[
    "ready",
    "suspended",
    "credential_missing",
    "address_changed",
    "no_tool_enabled",
    "platform_not_ready",
    "no_longer_offered",
    "pending",
    "deleting",
    "invalid",
]
"""The values of :class:`McpServerState`, which arguments take as plain strings too."""
