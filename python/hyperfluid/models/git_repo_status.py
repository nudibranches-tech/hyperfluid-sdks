# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GitRepoStatus(BaseModel):
    """A workstation repository with the live state of its clone. This is what the
    Source Control panel's repo switcher renders: one entry per repo, each with
    enough state to show a badge without a round-trip per repo."""

    branch: str
    """Current branch. Empty when not cloned."""

    cloned: bool
    """False when the directory is not (yet) a git clone in the pod: the
    workstation was just created, the clone failed, or the repo was added
    while the pod was down."""

    dir: str
    """Clone directory under `/workspace` — the value to pass back as `repo`."""

    dirty: bool
    """Whether the working tree has uncommitted changes."""

    is_primary: bool

    url: str

    id: UUID | None = None
    """`null` for the primary repository, which cannot be removed."""
