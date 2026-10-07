# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class IcebergColumnDefinition(BaseModel):
    """Column definition for table creation"""

    data_type: str

    name: str

    nullable: bool

    comment: str | None | Unset = UNSET
