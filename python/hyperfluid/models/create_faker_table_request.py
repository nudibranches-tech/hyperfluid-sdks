# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateFakerTableRequest(BaseModel):
    """The `CreateFakerTableRequest` object."""

    name: str

    sql_request: str
