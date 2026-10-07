# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretScope(StrEnum):
    """Visibility scope of a secret. Immutable after creation."""

    ORGANIZATION = "organization"
    USER = "user"


SecretScopeLiteral: t.TypeAlias = t.Literal["organization", "user"]
"""The values of :class:`SecretScope`, which arguments take as plain strings too."""
