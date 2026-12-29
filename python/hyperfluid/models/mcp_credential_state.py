# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpCredentialState(StrEnum):
    """Where a credential stands."""

    NOT_NEEDED = "not_needed"
    MISSING = "missing"
    PENDING = "pending"
    READY = "ready"
    ADDRESS_CHANGED = "address_changed"
    INVALID = "invalid"
    STORE_UNAVAILABLE = "store_unavailable"


McpCredentialStateLiteral: t.TypeAlias = t.Literal[
    "not_needed",
    "missing",
    "pending",
    "ready",
    "address_changed",
    "invalid",
    "store_unavailable",
]
"""The values of :class:`McpCredentialState`, which arguments take as plain strings too."""
