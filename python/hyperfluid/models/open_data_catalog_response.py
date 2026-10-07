# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .open_data_dataset_response import OpenDataDatasetResponse


@dataclasses.dataclass(kw_only=True)
class OpenDataCatalogResponse(BaseModel):
    """The `OpenDataCatalogResponse` object."""

    datasets: list[OpenDataDatasetResponse]
