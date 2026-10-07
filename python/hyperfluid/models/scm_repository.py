# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScmRepository(BaseModel):
    """A repository the user can pick to clone into a dev-workstation."""

    clone_url: str
    """HTTPS clone URL, ready to use as the workstation's `repo_url`. Built
    server-side from an origin the console validated — github.com for a
    GitHub credential, the credential's own instance for GitLab — because a
    self-managed GitLab is only knowable from the credential, and because
    this string decides what a workstation fetches and offers its token to."""

    default_branch: str
    """Default branch — pre-fills the branch picker as a sensible starting point."""

    full_name: str
    """Canonical path identifier: `owner/name` on GitHub, and the full
    `group/subgroup/project` path on GitLab, where namespaces nest. Pass it
    back verbatim as the `repo` parameter of the branches endpoint."""

    html_url: str
    """Browsable URL on the forge the credential points at, behind the picker's
    open-in-a-new-tab link."""

    private: bool

    updated_at: str
    """ISO-8601 timestamp of the last push, used to sort and label the picker
    rows ("Updated 3 days ago")."""

    description: str | None = None
    """Short description for the picker subtitle, if the SCM has one."""
