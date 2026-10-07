# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .table_classification_response import TableClassificationResponse


@dataclasses.dataclass(kw_only=True)
class ListTableClassificationsResponse(BaseModel):
    """Response for list of table classifications."""

    classifications: list[TableClassificationResponse]
