# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OpenFlinkSqlSessionResponse(BaseModel):
    """The `OpenFlinkSqlSessionResponse` object."""

    session_id: UUID
