# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionRepositoryDeletedLog(BaseModel):
    """The `HelmConversionRepositoryDeletedLog` object."""

    harbor_id: UUID

    repository_id: UUID
