# this file is @generated
import typing as t

from ..serialization import StrEnum


class AirflowConnectionPermissionLevel(StrEnum):
    """Permission level granted to the user on the target database."""

    VIEWER = "viewer"
    EDITOR = "editor"


AirflowConnectionPermissionLevelLiteral: t.TypeAlias = t.Literal["viewer", "editor"]
"""The values of :class:`AirflowConnectionPermissionLevel`, which arguments take as plain strings too."""
