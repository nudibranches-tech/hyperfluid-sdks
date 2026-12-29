# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .github_connection_target_kind import GithubConnectionTargetKind


@dataclasses.dataclass(kw_only=True)
class GithubConnectionTarget(BaseModel):
    """One place a stored `GithubConnection` can register a runner pool, as GitHub
    itself reports it."""

    can_manage_runners: bool
    """Whether the credential really carries runner-management rights here."""

    kind: GithubConnectionTargetKind

    login: str
    """Organization or user login, e.g. `nudibranches-tech`. Validated against
    the GitHub login character set before being echoed."""

    installation_id: int | None = None
    """The App installation id backing this target. Always set for a
    `github_app` connection (and always the one the connection is pinned
    to); always `null` for a `pat` connection, which has no installation."""
