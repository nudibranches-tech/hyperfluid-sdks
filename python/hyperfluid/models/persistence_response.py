# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PersistenceResponse(BaseModel):
    """One persistent volume attached to the container, as returned to the UI."""

    mount_path: str

    name: str

    size: str

    storage_class: str | None = None
