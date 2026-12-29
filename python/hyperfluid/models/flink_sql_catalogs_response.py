# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkSqlCatalogsResponse(BaseModel):
    """The `FlinkSqlCatalogsResponse` object."""

    catalogs: list[str]
