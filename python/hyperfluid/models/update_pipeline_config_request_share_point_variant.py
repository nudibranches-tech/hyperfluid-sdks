# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_s3_bucket import ExternalS3Bucket, ExternalS3BucketParam
    from .update_share_point_source_config import (
        UpdateSharePointSourceConfig,
        UpdateSharePointSourceConfigParam,
    )


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestSharePointVariant(BaseModel):
    """SharePoint: update the site, library, folder, Entra ID credential or
    destination of an existing connector."""

    source: UpdateSharePointSourceConfig

    type: t.Literal["share_point"] = "share_point"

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


class _UpdatePipelineConfigRequestSharePointVariantParamRequired(t.TypedDict):
    source: UpdateSharePointSourceConfig | UpdateSharePointSourceConfigParam

    type: t.Literal["share_point"]


class UpdatePipelineConfigRequestSharePointVariantParam(
    _UpdatePipelineConfigRequestSharePointVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestSharePointVariant` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str | None
    """Name of the destination bucket (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's.
    Exactly one of `bucket_name` and `external_destination` is required."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | ExternalS3BucketParam | None

    schedule: str | None
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged. Must keep the pipeline's existing run cadence *kind* - a
    one-off connector cannot become recurring through this endpoint, and
    vice versa, because that also means swapping the underlying
    Kubernetes `Job` for a `CronJob` (or back), which the platform does
    not do to a live pipeline. Delete and recreate the connector to change
    that."""
