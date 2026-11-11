# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExtensionEnsure(StrEnum):
    """Whether a managed extension should exist in the database."""

    PRESENT = "present"
    ABSENT = "absent"


ExtensionEnsureLiteral: t.TypeAlias = t.Literal["present", "absent"]
"""The values of :class:`ExtensionEnsure`, which arguments take as plain strings too."""
