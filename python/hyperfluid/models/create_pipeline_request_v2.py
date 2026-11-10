# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .create_pipeline_request_v2_context_enricher_variant import (
    CreatePipelineRequestV2ContextEnricherVariant,
    CreatePipelineRequestV2ContextEnricherVariantParam,
)
from .create_pipeline_request_v2_copy_variant import (
    CreatePipelineRequestV2CopyVariant,
    CreatePipelineRequestV2CopyVariantParam,
)
from .create_pipeline_request_v2_decision_scan_variant import (
    CreatePipelineRequestV2DecisionScanVariant,
    CreatePipelineRequestV2DecisionScanVariantParam,
)
from .create_pipeline_request_v2_file_router_variant import (
    CreatePipelineRequestV2FileRouterVariant,
    CreatePipelineRequestV2FileRouterVariantParam,
)
from .create_pipeline_request_v2_file_sorter_variant import (
    CreatePipelineRequestV2FileSorterVariant,
    CreatePipelineRequestV2FileSorterVariantParam,
)
from .create_pipeline_request_v2_inbound_email_variant import (
    CreatePipelineRequestV2InboundEmailVariant,
    CreatePipelineRequestV2InboundEmailVariantParam,
)
from .create_pipeline_request_v2_open_data_variant import (
    CreatePipelineRequestV2OpenDataVariant,
    CreatePipelineRequestV2OpenDataVariantParam,
)
from .create_pipeline_request_v2_page_splitter_variant import (
    CreatePipelineRequestV2PageSplitterVariant,
    CreatePipelineRequestV2PageSplitterVariantParam,
)
from .create_pipeline_request_v2_share_point_variant import (
    CreatePipelineRequestV2SharePointVariant,
    CreatePipelineRequestV2SharePointVariantParam,
)
from .create_pipeline_request_v2_trino_variant import (
    CreatePipelineRequestV2TrinoVariant,
    CreatePipelineRequestV2TrinoVariantParam,
)
from .create_pipeline_request_v2g_drive_variant import (
    CreatePipelineRequestV2gDriveVariant,
    CreatePipelineRequestV2gDriveVariantParam,
)
from .create_pipeline_request_v2s3_copy_variant import (
    CreatePipelineRequestV2s3CopyVariant,
    CreatePipelineRequestV2s3CopyVariantParam,
)

CreatePipelineRequestV2: t.TypeAlias = t.Annotated[
    CreatePipelineRequestV2FileSorterVariant
    | CreatePipelineRequestV2TrinoVariant
    | CreatePipelineRequestV2FileRouterVariant
    | CreatePipelineRequestV2CopyVariant
    | CreatePipelineRequestV2s3CopyVariant
    | CreatePipelineRequestV2PageSplitterVariant
    | CreatePipelineRequestV2ContextEnricherVariant
    | CreatePipelineRequestV2gDriveVariant
    | CreatePipelineRequestV2InboundEmailVariant
    | CreatePipelineRequestV2OpenDataVariant
    | CreatePipelineRequestV2SharePointVariant
    | CreatePipelineRequestV2DecisionScanVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "file_sorter": CreatePipelineRequestV2FileSorterVariant,
            "trino": CreatePipelineRequestV2TrinoVariant,
            "file_router": CreatePipelineRequestV2FileRouterVariant,
            "copy": CreatePipelineRequestV2CopyVariant,
            "s3_copy": CreatePipelineRequestV2s3CopyVariant,
            "page_splitter": CreatePipelineRequestV2PageSplitterVariant,
            "context_enricher": CreatePipelineRequestV2ContextEnricherVariant,
            "g_drive": CreatePipelineRequestV2gDriveVariant,
            "inbound_email": CreatePipelineRequestV2InboundEmailVariant,
            "open_data": CreatePipelineRequestV2OpenDataVariant,
            "share_point": CreatePipelineRequestV2SharePointVariant,
            "decision_scan": CreatePipelineRequestV2DecisionScanVariant,
        },
    ),
]
"""Discriminated union for pipeline creation requests

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

CreatePipelineRequestV2Param: t.TypeAlias = (
    CreatePipelineRequestV2FileSorterVariantParam
    | CreatePipelineRequestV2TrinoVariantParam
    | CreatePipelineRequestV2FileRouterVariantParam
    | CreatePipelineRequestV2CopyVariantParam
    | CreatePipelineRequestV2s3CopyVariantParam
    | CreatePipelineRequestV2PageSplitterVariantParam
    | CreatePipelineRequestV2ContextEnricherVariantParam
    | CreatePipelineRequestV2gDriveVariantParam
    | CreatePipelineRequestV2InboundEmailVariantParam
    | CreatePipelineRequestV2OpenDataVariantParam
    | CreatePipelineRequestV2SharePointVariantParam
    | CreatePipelineRequestV2DecisionScanVariantParam
)
"""The JSON of a :data:`CreatePipelineRequestV2` variant as a dict, its `type` naming it: methods take either."""
