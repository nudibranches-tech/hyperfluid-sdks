# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_page_splitter_pipeline_request import CreatePageSplitterPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2PageSplitterVariant(BaseModel):
    """PageSplitter: splits OCR'd documents by page number"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_page_splitter_pipeline_request",)

    create_page_splitter_pipeline_request: CreatePageSplitterPipelineRequest

    type: t.Literal["page_splitter"] = "page_splitter"
