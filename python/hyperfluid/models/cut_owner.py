# this file is @generated
import typing as t

from ..serialization import StrEnum


class CutOwner(StrEnum):
    """Who cut the path, and so who may restore it."""

    ORGANIZATION = "organization"
    PLATFORM = "platform"


CutOwnerLiteral: t.TypeAlias = t.Literal["organization", "platform"]
"""The values of :class:`CutOwner`, which arguments take as plain strings too."""
