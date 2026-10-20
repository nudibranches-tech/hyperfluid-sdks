# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .update_g_drive_source_config import UpdateGDriveSourceConfig


@dataclasses.dataclass(kw_only=True)
class UpdateGDrivePipelineRequest(BaseModel):
    """Update a GDrive connector's settings. Same contract as
    [`UpdateSharePointPipelineRequest`] - see it for what is and is not
    editable and why; the two connectors share one pipeline shape
    ([`Self`]'s sibling `create_gdrive_pipeline_crd`/`create_sharepoint_pipeline_crd`
    are deliberately identical, differing only in `source`)."""

    bucket_name: str
    """HFBucket CRD name (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's."""

    source: UpdateGDriveSourceConfig

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    schedule: str | None | Unset = UNSET
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    one-off/recurring switch is refused."""
