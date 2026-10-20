# this file is @generated
import typing as t

from ..serialization import StrEnum


class GitProvider(StrEnum):
    """Git hosting provider of an image source."""

    GITHUB = "github"
    GITLAB = "gitlab"
    FORGEJO = "forgejo"


GitProviderLiteral: t.TypeAlias = t.Literal["github", "gitlab", "forgejo"]
"""The values of :class:`GitProvider`, which arguments take as plain strings too."""
