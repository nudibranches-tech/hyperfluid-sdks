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
class AtlasProcedureRevision(BaseModel):
    """The `AtlasProcedureRevision` object."""

    content: AtlasSaveEntry

    created_at: datetime

    revision: int

    actor_id: UUID | None = None
