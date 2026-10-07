# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_save_entry import AtlasSaveEntry


@dataclasses.dataclass(kw_only=True)
class AtlasEntry(BaseModel):
    """The `AtlasEntry` object."""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("atlas_save_entry",)

    atlas_save_entry: AtlasSaveEntry

    id: UUID

    owner_id: UUID

    revision: int

    updated_at: datetime
