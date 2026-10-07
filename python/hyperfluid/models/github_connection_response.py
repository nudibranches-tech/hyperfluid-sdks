# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GithubConnectionResponse(BaseModel):
    """Metadata for a stored `GithubConnection` (never includes the credential)."""

    base_url: str
    """GitHub base URL (`https://github.com` unless GHES)."""

    created_at: datetime

    kind: str
    """`"pat"` or `"github_app"`."""

    name: str
    """Connection name (leaf, as used in `CreateGithubRunnerRequest.connection`)."""
