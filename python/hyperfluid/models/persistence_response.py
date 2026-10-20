# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .persistence_access import PersistenceAccess


@dataclasses.dataclass(kw_only=True)
class PersistenceResponse(BaseModel):
    """One persistent volume attached to the container, as returned to the UI."""

    access: PersistenceAccess

    mount_path: str

    name: str

    size: str

    storage_class: str | None = None
