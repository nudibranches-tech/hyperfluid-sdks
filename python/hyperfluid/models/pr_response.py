# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrResponse(BaseModel):
    """The `PrResponse` object."""

    branch: str
    """Branch the changes were pushed to."""

    state: str
    """PR state at creation time. Always `OPEN` for a freshly created PR; the
    live state is fetched separately via the PR list."""

    url: str
    """Web URL of the pull request the pod opened, or of the merge request on
    GitLab."""

    number: int | None = None
    """PR number, parsed from the URL (`…/pull/{number}`, `…/pulls/{number}`, or
    `…/-/merge_requests/{number}`, which on GitLab is the per-project `iid`).
    `None` when the forge answered with a URL in an unexpected shape."""
