# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .update_g_drive_source_config import (
        UpdateGDriveSourceConfig,
        UpdateGDriveSourceConfigParam,
    )


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestGDriveVariant(BaseModel):
    """GDrive: update the service account, shared drive, folder or
    destination of an existing connector."""

    bucket_name: str
    """HFBucket CRD name (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's."""

    source: UpdateGDriveSourceConfig | UpdateGDriveSourceConfigParam

    type: t.Literal["g_drive"] = "g_drive"

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    schedule: str | None | Unset = UNSET
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    one-off/recurring switch is refused."""


class _UpdatePipelineConfigRequestGDriveVariantParamRequired(t.TypedDict):
    bucket_name: str
    """HFBucket CRD name (must be Ready). The destination is resolved in the
    harbor that owns the bucket, which may differ from the pipeline's."""

    source: UpdateGDriveSourceConfig | UpdateGDriveSourceConfigParam

    type: t.Literal["g_drive"]


class UpdatePipelineConfigRequestGDriveVariantParam(
    _UpdatePipelineConfigRequestGDriveVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestGDriveVariant` as a dict, keyed by its JSON names: methods take either."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    schedule: str | None
    """New cron expression or `"one_off"`. Omit to leave the schedule
    unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
    one-off/recurring switch is refused."""
