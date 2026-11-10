# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GithubRunnerScopeRepoVariant(BaseModel):
    """Register on a single repository. Requires the far broader
    `Administration: read & write` App permission."""

    kind: t.Literal["repo"] = "repo"

    name: str
    """Repository name."""

    owner: str
    """Repository owner (user or organization login)."""


class GithubRunnerScopeRepoVariantParam(t.TypedDict):
    """The JSON of :class:`GithubRunnerScopeRepoVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["repo"]

    name: str
    """Repository name."""

    owner: str
    """Repository owner (user or organization login)."""
