# this file is @generated
import typing as t

from ..serialization import StrEnum


class AccessThrough(StrEnum):
    """How the principal holds the access."""

    ORG_ROLE = "org_role"
    ROLE_BINDING = "role_binding"
    DIRECT = "direct"
    GROUP = "group"


AccessThroughLiteral: t.TypeAlias = t.Literal[
    "org_role", "role_binding", "direct", "group"
]
"""The values of :class:`AccessThrough`, which arguments take as plain strings too."""
