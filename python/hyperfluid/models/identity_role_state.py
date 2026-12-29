# this file is @generated
import typing as t

from ..serialization import StrEnum


class IdentityRoleState(StrEnum):
    """Where the caller's database role stands."""

    NOT_ENROLLED = "not_enrolled"
    PENDING = "pending"
    READY = "ready"
    CONFLICT = "conflict"
    DISABLED = "disabled"


IdentityRoleStateLiteral: t.TypeAlias = t.Literal[
    "not_enrolled", "pending", "ready", "conflict", "disabled"
]
"""The values of :class:`IdentityRoleState`, which arguments take as plain strings too."""
