# this file is @generated
import typing as t

from ..serialization import StrEnum


class NextflowScmPlatform(StrEnum):
    """Git hosting platforms Nextflow's SCM file knows. Serialised lowercase,
    which is also the spelling Nextflow expects in `platform = '…'`."""

    GITHUB = "github"
    GITLAB = "gitlab"
    GITEA = "gitea"
    BITBUCKET = "bitbucket"


NextflowScmPlatformLiteral: t.TypeAlias = t.Literal[
    "github", "gitlab", "gitea", "bitbucket"
]
"""The values of :class:`NextflowScmPlatform`, which arguments take as plain strings too."""
