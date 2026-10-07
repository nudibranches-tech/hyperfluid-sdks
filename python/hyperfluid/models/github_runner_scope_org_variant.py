# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GithubRunnerScopeOrgVariant(BaseModel):
    """Register at the GitHub organization level — the preferred scope (the
    GitHub App needs only `Self-hosted runners: read & write`)."""

    kind: t.Literal["org"] = "org"

    login: str
    """GitHub organization login (e.g. `nudibranches-tech`)."""
