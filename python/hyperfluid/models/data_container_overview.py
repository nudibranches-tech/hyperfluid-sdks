# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DataContainerOverview(BaseModel):
    """A summary of a data container"""

    data_dock_id: UUID

    id: UUID

    kind: str

    name: str
