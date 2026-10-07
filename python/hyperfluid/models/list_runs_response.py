# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_run import PipelineRun


@dataclasses.dataclass(kw_only=True)
class ListRunsResponse(BaseModel):
    """The `ListRunsResponse` object."""

    runs: list[PipelineRun]
