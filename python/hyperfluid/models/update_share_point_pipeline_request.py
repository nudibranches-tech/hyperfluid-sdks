# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_s3_bucket import ExternalS3Bucket
    from .update_share_point_source_config import UpdateSharePointSourceConfig


@dataclasses.dataclass(kw_only=True)
class UpdateSharePointPipelineRequest(BaseModel):
    """Update a SharePoint connector's settings without recreating the pipeline."""

    source: UpdateSharePointSourceConfig

    bucket_name: str | None = None
    """Name of the destination bucket (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's.
    Exactly one of `bucket_name` and `external_destination` is required."""

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | None = None

    schedule: str | None = None
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged. Must keep the pipeline's existing run cadence *kind* - a
    one-off connector cannot become recurring through this endpoint, and
    vice versa, because that also means swapping the underlying
    Kubernetes `Job` for a `CronJob` (or back), which the platform does
    not do to a live pipeline. Delete and recreate the connector to change
    that."""
