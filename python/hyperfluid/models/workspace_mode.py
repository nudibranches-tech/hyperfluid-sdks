# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkspaceMode(StrEnum):
    """The values of `WorkspaceMode`; others are kept as received."""

    REPOSITORY = "repository"
    NEW_WORKTREE = "new_worktree"
    EXISTING_WORKTREE = "existing_worktree"
    BRANCH = "branch"


WorkspaceModeLiteral: t.TypeAlias = t.Literal[
    "repository", "new_worktree", "existing_worktree", "branch"
]
"""The values of :class:`WorkspaceMode`, which arguments take as plain strings too."""
