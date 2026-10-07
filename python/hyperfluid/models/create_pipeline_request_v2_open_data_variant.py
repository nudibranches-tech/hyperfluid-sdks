# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_open_data_pipeline_request import CreateOpenDataPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2OpenDataVariant(BaseModel):
    """OpenData: download open data CSV and load into Iceberg table"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_open_data_pipeline_request",)

    create_open_data_pipeline_request: CreateOpenDataPipelineRequest

    type: t.Literal["open_data"] = "open_data"
