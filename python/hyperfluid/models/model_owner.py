# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelOwner(StrEnum):
    """Whether a model is one of the platform's or one of the organization's own."""

    SHARED = "shared"
    ORGANIZATION = "organization"


ModelOwnerLiteral: t.TypeAlias = t.Literal["shared", "organization"]
"""The values of :class:`ModelOwner`, which arguments take as plain strings too."""
