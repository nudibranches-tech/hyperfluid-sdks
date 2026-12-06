# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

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

    source: UpdateSharePointSourceConfig | UpdateSharePointSourceConfigParam

    type: t.Literal["share_point"] = "share_point"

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
    unchanged. Must keep the pipeline's existing run cadence *kind* - a
    one-off connector cannot become recurring through this endpoint, and
    vice versa, because that also means swapping the underlying
    Kubernetes `Job` for a `CronJob` (or back), which the operator does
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
    """HFBucket CRD name (must be Ready). The destination is resolved in the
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
    Kubernetes `Job` for a `CronJob` (or back), which the operator does
    not do to a live pipeline. Delete and recreate the connector to change
    that."""
