# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_kind import ChangeKind
    from .change_status import ChangeStatus


@dataclasses.dataclass(kw_only=True)
class Change(BaseModel):
    """A Change: a branch of the product's repository, `openspec/changes/<slug>/` for its Spec side."""

    author_id: UUID

    base_sha: str
    """The commit of `main` the branch started from, or was last brought up to date with."""

    branch: str

    contributors: list[UUID]
    """The author and everyone who wrote to the branch or edited its Plan."""

    created_at: datetime

    head_sha: str

    id: UUID

    kind: ChangeKind

    number: int

    product_id: UUID

    slug: str

    status: ChangeStatus

    title: str

    updated_at: datetime

    why: str

    closed_at: datetime | None = None

    closed_by: UUID | None = None

    merged_at: datetime | None = None

    merged_by: UUID | None = None

    merged_sha: str | None = None
    """The commit that became `main` when the Change merged."""

    merged_version: int | None = None

    pr_url: str | None = None
    """The forge's page for the Change."""

    submitted_at: datetime | None = None

    submitted_by: UUID | None = None
    """Who submitted it for review, and when; cleared when it is withdrawn."""
