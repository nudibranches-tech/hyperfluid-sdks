# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScmSecretScope(StrEnum):
    """The values of `ScmSecretScope`; others are kept as received."""

    PRIVATE = "private"
    ORGANIZATION = "organization"


ScmSecretScopeLiteral: t.TypeAlias = t.Literal["private", "organization"]
"""The values of :class:`ScmSecretScope`, which arguments take as plain strings too."""
