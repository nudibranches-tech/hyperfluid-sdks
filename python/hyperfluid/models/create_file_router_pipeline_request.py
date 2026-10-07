# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .destination_config import DestinationConfig
    from .file_sorter_source_config import FileSorterSourceConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateFileRouterPipelineRequest(BaseModel):
    """FileRouter pipeline request"""

    pipeline: PipelineMetadata

    routing_rules: dict[str, list[DestinationConfig]]
    """Routing rules: label -> list of destinations"""

    source: FileSorterSourceConfig

    default_route: DestinationConfig | None | Unset = UNSET
