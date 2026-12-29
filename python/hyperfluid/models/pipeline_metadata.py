# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class PipelineMetadata(BaseModel):
    """Pipeline metadata configuration (common to all pipeline types)"""

    harbor_id: UUID
    """The harbor the pipeline belongs to; the pipeline runs in that harbor's
    namespace."""

    name: str
    """Pipeline name"""

    organization_id: UUID
    """Organization ID"""

    organization_slug: str
    """Organization slug."""

    egress: WorkloadEgress | None = None

    enabled: bool | None = None
    """Whether the pipeline is enabled. A disabled pipeline is created
    suspended and runs nothing until it is resumed."""

    max_duration_minutes: int | None = None
    """Wall-clock budget for one run, in minutes (1..=1440)."""

    schedule: str | None = None
    """Cron expression (5-field), "one_off" for a one-time run, or "manual" for
    a pipeline that only runs when a run is asked for."""

    trigger_immediate_run: bool | None = None
    """When true, spawn an immediate Job in addition to the CronJob on creation.
    Only meaningful for scheduled (non-one_off), enabled pipelines."""


class _PipelineMetadataParamRequired(t.TypedDict):
    harbor_id: UUID
    """The harbor the pipeline belongs to; the pipeline runs in that harbor's
    namespace."""

    name: str
    """Pipeline name"""

    organization_id: UUID
    """Organization ID"""

    organization_slug: str
    """Organization slug."""


class PipelineMetadataParam(_PipelineMetadataParamRequired, total=False):
    """The JSON of :class:`PipelineMetadata` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    enabled: bool
    """Whether the pipeline is enabled. A disabled pipeline is created
    suspended and runs nothing until it is resumed."""

    max_duration_minutes: int | None
    """Wall-clock budget for one run, in minutes (1..=1440)."""

    schedule: str | None
    """Cron expression (5-field), "one_off" for a one-time run, or "manual" for
    a pipeline that only runs when a run is asked for."""

    trigger_immediate_run: bool
    """When true, spawn an immediate Job in addition to the CronJob on creation.
    Only meaningful for scheduled (non-one_off), enabled pipelines."""
