# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .external_s3_bucket import ExternalS3Bucket, ExternalS3BucketParam
    from .update_g_drive_source_config import (
        UpdateGDriveSourceConfig,
        UpdateGDriveSourceConfigParam,
    )


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestGDriveVariant(BaseModel):
    """GDrive: update the service account, shared drive, folder or
    destination of an existing connector."""

    source: UpdateGDriveSourceConfig | UpdateGDriveSourceConfigParam

    type: t.Literal["g_drive"] = "g_drive"

    bucket_name: str | None | Unset = UNSET
    """HFBucket CRD name (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's.
    Exactly one of `bucket_name` and `external_destination` is required."""

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | ExternalS3BucketParam | None | Unset = (
        UNSET
    )

    schedule: str | None | Unset = UNSET
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    one-off/recurring switch is refused."""


class _UpdatePipelineConfigRequestGDriveVariantParamRequired(t.TypedDict):
    source: UpdateGDriveSourceConfig | UpdateGDriveSourceConfigParam

    type: t.Literal["g_drive"]


class UpdatePipelineConfigRequestGDriveVariantParam(
    _UpdatePipelineConfigRequestGDriveVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestGDriveVariant` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str | None
    """HFBucket CRD name (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's.
    Exactly one of `bucket_name` and `external_destination` is required."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | ExternalS3BucketParam | None

    schedule: str | None
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    one-off/recurring switch is refused."""
