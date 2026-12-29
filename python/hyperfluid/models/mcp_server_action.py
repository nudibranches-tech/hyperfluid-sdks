# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpServerAction(StrEnum):
    """What a member did to a tool server of their organization."""

    ENABLED = "enabled"
    UPDATED = "updated"
    SUSPENDED = "suspended"
    RESUMED = "resumed"
    REMOVED = "removed"
    CREDENTIAL_SET = "credential_set"
    CREDENTIAL_REMOVED = "credential_removed"


McpServerActionLiteral: t.TypeAlias = t.Literal[
    "enabled",
    "updated",
    "suspended",
    "resumed",
    "removed",
    "credential_set",
    "credential_removed",
]
"""The values of :class:`McpServerAction`, which arguments take as plain strings too."""
