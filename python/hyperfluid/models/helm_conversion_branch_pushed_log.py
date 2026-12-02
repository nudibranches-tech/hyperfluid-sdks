# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionBranchPushedLog(BaseModel):
    """The `HelmConversionBranchPushedLog` object."""

    base_branch: str

    branch: str

    commit_sha: str

    harbor_id: UUID

    remote_url: str

    requester: UUID

    run_id: UUID

    base_sha: str | None = None

    write_secret_id: UUID | None = None
