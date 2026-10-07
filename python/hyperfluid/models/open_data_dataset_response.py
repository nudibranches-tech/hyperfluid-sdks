# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .open_data_column_response import OpenDataColumnResponse


@dataclasses.dataclass(kw_only=True)
class OpenDataDatasetResponse(BaseModel):
    """The `OpenDataDatasetResponse` object."""

    columns: list[OpenDataColumnResponse]

    csv_delimiter: str

    description: str

    estimated_size_mb: int

    id: str

    license: str

    name: str

    provider: str

    update_frequency: str

    url: str
