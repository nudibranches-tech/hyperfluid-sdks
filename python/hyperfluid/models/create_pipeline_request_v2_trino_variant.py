# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_trino_pipeline_request import CreateTrinoPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2TrinoVariant(BaseModel):
    """Trino-based pipelines: Markitdown, HephaistosPdfeed, Labelizer"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_trino_pipeline_request",)

    create_trino_pipeline_request: CreateTrinoPipelineRequest

    type: t.Literal["trino"] = "trino"
