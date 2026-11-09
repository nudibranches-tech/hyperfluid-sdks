# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_entry_kind import AtlasEntryKind, AtlasEntryKindLiteral
    from .atlas_status import AtlasStatus, AtlasStatusLiteral
    from .atlas_visibility import AtlasVisibility, AtlasVisibilityLiteral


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


class _AtlasSaveEntryParamRequired(t.TypedDict):
    expected_revision: int

    kind: AtlasEntryKind | AtlasEntryKindLiteral


class AtlasSaveEntryParam(_AtlasSaveEntryParamRequired, total=False):
    """The JSON of :class:`AtlasSaveEntry` as a dict, keyed by its JSON names: methods take either."""

    body: str

    doc_id: str

    doc_ids: list[str]

    section_id: str

    status: AtlasStatus | AtlasStatusLiteral

    title: str

    visibility: AtlasVisibility | AtlasVisibilityLiteral
