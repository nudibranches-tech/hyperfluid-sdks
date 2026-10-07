# this file is @generated
import typing as t

from ..serialization import StrEnum


class GithubConnectionTargetKind(StrEnum):
    """Whether a discovered target is a GitHub organization or a user account."""

    ORGANIZATION = "organization"
    USER = "user"


GithubConnectionTargetKindLiteral: t.TypeAlias = t.Literal["organization", "user"]
"""The values of :class:`GithubConnectionTargetKind`, which arguments take as plain strings too."""
