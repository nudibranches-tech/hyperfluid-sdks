# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class WorkstationRepositoryInput(BaseModel):
    """A repository to clone into a workstation. Used both at create time (for the
    additional repositories) and by the add-a-repository endpoint."""

    url: str
    """http(s) clone URL."""

    provider: str | None | Unset = UNSET
    """SCM provider: `github`, `gitlab` or `forgejo`. Must match the
    workstation's primary provider — the in-pod git credential helper is
    host-blind, so a single token has to work for every repository. With
    `gitlab` that means the same instance too, self-managed or not."""

    repo_ref: str | None | Unset = UNSET
    """Branch/tag to check out. Defaults to `main`."""
