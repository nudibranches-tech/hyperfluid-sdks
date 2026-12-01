# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeRepositoryProviderDto(StrEnum):
    """The values of `CodeRepositoryProviderDto`; others are kept as received."""

    GITHUB = "github"
    GITLAB = "gitlab"
    FORGEJO = "forgejo"


CodeRepositoryProviderDtoLiteral: t.TypeAlias = t.Literal["github", "gitlab", "forgejo"]
"""The values of :class:`CodeRepositoryProviderDto`, which arguments take as plain strings too."""
