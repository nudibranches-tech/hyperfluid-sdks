# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .update_pipeline_config_request_connector_ingest_variant import (
    UpdatePipelineConfigRequestConnectorIngestVariant,
    UpdatePipelineConfigRequestConnectorIngestVariantParam,
)
from .update_pipeline_config_request_context_enricher_variant import (
    UpdatePipelineConfigRequestContextEnricherVariant,
    UpdatePipelineConfigRequestContextEnricherVariantParam,
)
from .update_pipeline_config_request_decision_scan_variant import (
    UpdatePipelineConfigRequestDecisionScanVariant,
    UpdatePipelineConfigRequestDecisionScanVariantParam,
)
from .update_pipeline_config_request_file_sorter_variant import (
    UpdatePipelineConfigRequestFileSorterVariant,
    UpdatePipelineConfigRequestFileSorterVariantParam,
)
from .update_pipeline_config_request_g_drive_variant import (
    UpdatePipelineConfigRequestGDriveVariant,
    UpdatePipelineConfigRequestGDriveVariantParam,
)
from .update_pipeline_config_request_inbound_email_variant import (
    UpdatePipelineConfigRequestInboundEmailVariant,
    UpdatePipelineConfigRequestInboundEmailVariantParam,
)
from .update_pipeline_config_request_open_data_variant import (
    UpdatePipelineConfigRequestOpenDataVariant,
    UpdatePipelineConfigRequestOpenDataVariantParam,
)
from .update_pipeline_config_request_page_splitter_variant import (
    UpdatePipelineConfigRequestPageSplitterVariant,
    UpdatePipelineConfigRequestPageSplitterVariantParam,
)
from .update_pipeline_config_request_s3_copy_variant import (
    UpdatePipelineConfigRequestS3CopyVariant,
    UpdatePipelineConfigRequestS3CopyVariantParam,
)
from .update_pipeline_config_request_schedule_variant import (
    UpdatePipelineConfigRequestScheduleVariant,
    UpdatePipelineConfigRequestScheduleVariantParam,
)
from .update_pipeline_config_request_share_point_variant import (
    UpdatePipelineConfigRequestSharePointVariant,
    UpdatePipelineConfigRequestSharePointVariantParam,
)
from .update_pipeline_config_request_trino_variant import (
    UpdatePipelineConfigRequestTrinoVariant,
    UpdatePipelineConfigRequestTrinoVariantParam,
)

UpdatePipelineConfigRequest: t.TypeAlias = t.Annotated[
    UpdatePipelineConfigRequestSharePointVariant
    | UpdatePipelineConfigRequestGDriveVariant
    | UpdatePipelineConfigRequestTrinoVariant
    | UpdatePipelineConfigRequestFileSorterVariant
    | UpdatePipelineConfigRequestS3CopyVariant
    | UpdatePipelineConfigRequestPageSplitterVariant
    | UpdatePipelineConfigRequestContextEnricherVariant
    | UpdatePipelineConfigRequestDecisionScanVariant
    | UpdatePipelineConfigRequestInboundEmailVariant
    | UpdatePipelineConfigRequestOpenDataVariant
    | UpdatePipelineConfigRequestConnectorIngestVariant
    | UpdatePipelineConfigRequestScheduleVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "share_point": UpdatePipelineConfigRequestSharePointVariant,
            "g_drive": UpdatePipelineConfigRequestGDriveVariant,
            "trino": UpdatePipelineConfigRequestTrinoVariant,
            "file_sorter": UpdatePipelineConfigRequestFileSorterVariant,
            "s3_copy": UpdatePipelineConfigRequestS3CopyVariant,
            "page_splitter": UpdatePipelineConfigRequestPageSplitterVariant,
            "context_enricher": UpdatePipelineConfigRequestContextEnricherVariant,
            "decision_scan": UpdatePipelineConfigRequestDecisionScanVariant,
            "inbound_email": UpdatePipelineConfigRequestInboundEmailVariant,
            "open_data": UpdatePipelineConfigRequestOpenDataVariant,
            "connector_ingest": UpdatePipelineConfigRequestConnectorIngestVariant,
            "schedule": UpdatePipelineConfigRequestScheduleVariant,
        },
    ),
]
"""Discriminated union for pipeline *config update* requests: one variant per
pipeline shape, plus `schedule` for the edit every pipeline accepts.

A body states the settings the pipeline should end up with, not a patch.
The exceptions are credentials (left blank, a stored one is kept) and
`schedule` (omitted, the current one is kept). Name and environment never
change, nor does the one-off/recurring kind of the schedule.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

UpdatePipelineConfigRequestParam: t.TypeAlias = (
    UpdatePipelineConfigRequestSharePointVariantParam
    | UpdatePipelineConfigRequestGDriveVariantParam
    | UpdatePipelineConfigRequestTrinoVariantParam
    | UpdatePipelineConfigRequestFileSorterVariantParam
    | UpdatePipelineConfigRequestS3CopyVariantParam
    | UpdatePipelineConfigRequestPageSplitterVariantParam
    | UpdatePipelineConfigRequestContextEnricherVariantParam
    | UpdatePipelineConfigRequestDecisionScanVariantParam
    | UpdatePipelineConfigRequestInboundEmailVariantParam
    | UpdatePipelineConfigRequestOpenDataVariantParam
    | UpdatePipelineConfigRequestConnectorIngestVariantParam
    | UpdatePipelineConfigRequestScheduleVariantParam
)
"""The JSON of a :data:`UpdatePipelineConfigRequest` variant as a dict, its `type` naming it: methods take either."""
