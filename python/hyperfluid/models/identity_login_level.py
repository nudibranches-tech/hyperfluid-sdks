# this file is @generated
import typing as t

from ..serialization import StrEnum


class IdentityLoginLevel(StrEnum):
    """What a member may do in the database."""

    VIEWER = "viewer"
    EDITOR = "editor"


IdentityLoginLevelLiteral: t.TypeAlias = t.Literal["viewer", "editor"]
"""The values of :class:`IdentityLoginLevel`, which arguments take as plain strings too."""
