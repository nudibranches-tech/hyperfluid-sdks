# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .release_stage import ReleaseStage
    from .release_status import ReleaseStatus


@dataclasses.dataclass(kw_only=True)
class ReleaseSummary(BaseModel):
    """The `ReleaseSummary` object."""

    created_at: datetime

    created_by: UUID

    id: UUID

    patch: int
    """`N.k`: a patch on release N (S4); 0 for a release."""

    spec_version: int

    stage: ReleaseStage

    status: ReleaseStatus

    commit_sha: str | None = None
    """The commit of `main` it is made of."""

    content_hash: str | None = None

    number: int | None = None
    """`N`, cut when the release is made."""

    superseded_by: UUID | None = None
    """The release that replaced it before it reached Production."""

    tag: str | None = None
    """The forge tag on that commit, `<slug>/r<N>`, once it is built."""
