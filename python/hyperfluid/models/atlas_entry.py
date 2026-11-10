# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_entry_kind import AtlasEntryKind
    from .atlas_status import AtlasStatus
    from .atlas_visibility import AtlasVisibility


@dataclasses.dataclass(kw_only=True)
class AtlasEntry(BaseModel):
    """The `AtlasEntry` object."""

    expected_revision: int

    kind: AtlasEntryKind

    id: UUID

    owner_id: UUID

    revision: int

    updated_at: datetime

    body: str | None = None

    doc_id: str | None = None

    doc_ids: list[str] | None = None

    section_id: str | None = None

    status: AtlasStatus | None = None

    title: str | None = None

    visibility: AtlasVisibility | None = None
