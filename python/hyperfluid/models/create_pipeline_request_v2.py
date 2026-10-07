# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .create_pipeline_request_v2_context_enricher_variant import (
    CreatePipelineRequestV2ContextEnricherVariant,
)
from .create_pipeline_request_v2_copy_variant import CreatePipelineRequestV2CopyVariant
from .create_pipeline_request_v2_file_router_variant import (
    CreatePipelineRequestV2FileRouterVariant,
)
from .create_pipeline_request_v2_file_sorter_variant import (
    CreatePipelineRequestV2FileSorterVariant,
)
from .create_pipeline_request_v2_inbound_email_variant import (
    CreatePipelineRequestV2InboundEmailVariant,
)
from .create_pipeline_request_v2_open_data_variant import (
    CreatePipelineRequestV2OpenDataVariant,
)
from .create_pipeline_request_v2_page_splitter_variant import (
    CreatePipelineRequestV2PageSplitterVariant,
)
from .create_pipeline_request_v2_share_point_variant import (
    CreatePipelineRequestV2SharePointVariant,
)
from .create_pipeline_request_v2_trino_variant import (
    CreatePipelineRequestV2TrinoVariant,
)
from .create_pipeline_request_v2g_drive_variant import (
    CreatePipelineRequestV2gDriveVariant,
)
from .create_pipeline_request_v2s3_copy_variant import (
    CreatePipelineRequestV2s3CopyVariant,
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
        },
    ),
]
"""Discriminated union for pipeline creation requests

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
