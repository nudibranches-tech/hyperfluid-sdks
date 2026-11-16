# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScmRepoAccess(StrEnum):
    """The values of `ScmRepoAccess`; others are kept as received."""

    PUSH = "push"
    READ = "read"
    NONE = "none"
    UNKNOWN = "unknown"


ScmRepoAccessLiteral: t.TypeAlias = t.Literal["push", "read", "none", "unknown"]
"""The values of :class:`ScmRepoAccess`, which arguments take as plain strings too."""
