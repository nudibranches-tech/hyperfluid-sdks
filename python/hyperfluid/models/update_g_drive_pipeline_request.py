# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_s3_bucket import ExternalS3Bucket
    from .update_g_drive_source_config import UpdateGDriveSourceConfig


@dataclasses.dataclass(kw_only=True)
class UpdateGDrivePipelineRequest(BaseModel):
    """Update a GDrive connector's settings. Same contract as
    [`UpdateSharePointPipelineRequest`] - see it for what is and is not
    editable and why; the two connectors share one pipeline shape
    ([`Self`]'s sibling `create_gdrive_pipeline_crd`/`create_sharepoint_pipeline_crd`
    are deliberately identical, differing only in `source`)."""

    source: UpdateGDriveSourceConfig

    bucket_name: str | None = None
    """HFBucket CRD name (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's.
    Exactly one of `bucket_name` and `external_destination` is required."""

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | None = None

    schedule: str | None = None
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    one-off/recurring switch is refused."""
