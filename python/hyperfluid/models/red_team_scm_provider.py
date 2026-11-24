# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamScmProvider(StrEnum):
    """The values of `RedTeamScmProvider`; others are kept as received."""

    GITHUB = "github"
    GITLAB = "gitlab"
    FORGEJO = "forgejo"


RedTeamScmProviderLiteral: t.TypeAlias = t.Literal["github", "gitlab", "forgejo"]
"""The values of :class:`RedTeamScmProvider`, which arguments take as plain strings too."""
