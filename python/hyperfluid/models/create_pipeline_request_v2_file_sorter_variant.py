# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_file_sorter_request import CreateFileSorterRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2FileSorterVariant(BaseModel):
    """FileSorter: PDF OCR + Classification + Routing"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_file_sorter_request",)

    create_file_sorter_request: CreateFileSorterRequest

    type: t.Literal["file_sorter"] = "file_sorter"
