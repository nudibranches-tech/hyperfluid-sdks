# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportCondition(BaseModel):
    """Condition of the import CR, as the operator last wrote it."""

    message: str

    reason: str

    status: str

    type: str
