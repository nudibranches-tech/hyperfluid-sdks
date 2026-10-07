# this file is @generated
import typing as t

from ..serialization import StrEnum


class PermissionAction(StrEnum):
    """The standing permission policy for a tool, as opencode evaluates it before
    each invocation. `ask` prompts the user (surfaced as a `PendingPermission`),
    `allow` runs silently, `deny` blocks the call outright."""

    ASK = "ask"
    ALLOW = "allow"
    DENY = "deny"


PermissionActionLiteral: t.TypeAlias = t.Literal["ask", "allow", "deny"]
"""The values of :class:`PermissionAction`, which arguments take as plain strings too."""
