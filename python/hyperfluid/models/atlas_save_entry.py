# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_entry_kind import AtlasEntryKind
    from .atlas_status import AtlasStatus
    from .atlas_visibility import AtlasVisibility


@dataclasses.dataclass(kw_only=True)
class AtlasSaveEntry(BaseModel):
    """The `AtlasSaveEntry` object."""

    expected_revision: int

    kind: AtlasEntryKind

    body: str | None = None

    doc_id: str | None = None

    doc_ids: list[str] | None = None

    section_id: str | None = None

    status: AtlasStatus | None = None

    title: str | None = None

    visibility: AtlasVisibility | None = None
