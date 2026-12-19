# this file is @generated
import typing as t

from ..serialization import StrEnum


class AccessMode(StrEnum):
    """How accepting an invitation gives access."""

    LEGACY = "legacy"
    EXPLICIT = "explicit"


AccessModeLiteral: t.TypeAlias = t.Literal["legacy", "explicit"]
"""The values of :class:`AccessMode`, which arguments take as plain strings too."""
