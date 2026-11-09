# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .destination_config import DestinationConfig, DestinationConfigParam
    from .file_sorter_source_config import (
        FileSorterSourceConfig,
        FileSorterSourceConfigParam,
    )
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2FileRouterVariant(BaseModel):
    """FileRouter: S3-to-S3 routing based on labels"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    routing_rules: t.Mapping[
        str, t.Sequence[DestinationConfig | DestinationConfigParam]
    ]
    """Routing rules: label -> list of destinations"""

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["file_router"] = "file_router"

    default_route: DestinationConfig | DestinationConfigParam | None | Unset = UNSET


class _CreatePipelineRequestV2FileRouterVariantParamRequired(t.TypedDict):
    pipeline: PipelineMetadata | PipelineMetadataParam

    routing_rules: t.Mapping[
        str, t.Sequence[DestinationConfig | DestinationConfigParam]
    ]
    """Routing rules: label -> list of destinations"""

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["file_router"]


class CreatePipelineRequestV2FileRouterVariantParam(
    _CreatePipelineRequestV2FileRouterVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2FileRouterVariant` as a dict, keyed by its JSON names: methods take either."""

    default_route: DestinationConfig | DestinationConfigParam | None
