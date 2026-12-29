# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_artifact_response import FlinkArtifactResponse


@dataclasses.dataclass(kw_only=True)
class FlinkArtifactsPage(BaseModel):
    """The `FlinkArtifactsPage` object."""

    data: list[FlinkArtifactResponse]

    limit: int

    page: int

    total: int
