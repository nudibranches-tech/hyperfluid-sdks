# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CodePullRequestRequest(BaseModel):
    """The `CodePullRequestRequest` object."""

    body: str | None | Unset = UNSET

    draft: bool | None | Unset = UNSET
    """Open it as a draft (GitHub draft; `Draft:` title on GitLab, `WIP:` on
    Forgejo)."""

    repository: str | None | Unset = UNSET
    """The repository name; absent = the primary (first) one."""

    title: str | None | Unset = UNSET
    """Defaults to the session title. Also the message of the commit that
    takes the uncommitted work."""


class CodePullRequestRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`CodePullRequestRequest` as a dict, keyed by its JSON names: methods take either."""

    body: str | None

    draft: bool | None
    """Open it as a draft (GitHub draft; `Draft:` title on GitLab, `WIP:` on
    Forgejo)."""

    repository: str | None
    """The repository name; absent = the primary (first) one."""

    title: str | None
    """Defaults to the session title. Also the message of the commit that
    takes the uncommitted work."""
