# this file is @generated
import typing as t

from ..serialization import StrEnum


class PermissionLevel(StrEnum):
    """Permission level granted to the user on the target database."""

    VIEWER = "viewer"
    EDITOR = "editor"
    WRITER = "writer"


PermissionLevelLiteral: t.TypeAlias = t.Literal["viewer", "editor", "writer"]
"""The values of :class:`PermissionLevel`, which arguments take as plain strings too."""
