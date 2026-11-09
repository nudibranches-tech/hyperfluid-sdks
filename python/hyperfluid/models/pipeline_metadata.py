# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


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
    """Organization slug (used for Keycloak realm)"""

    enabled: bool | None = None
    """Whether the pipeline is enabled. A disabled pipeline is created
    suspended and runs nothing until it is resumed."""

    max_duration_minutes: int | None = None
    """Wall-clock budget for one run, in minutes (1..=1440).

    Omit it — the default — to let the run's budget follow its own cadence:
    three times the schedule's interval, clamped into 15 minutes ..= 6 hours.
    Set it for the run that genuinely needs longer than its cadence suggests,
    such as a bulk ingest on a tight polling schedule."""

    schedule: str | None = None
    """Cron expression (5-field) or "one_off" for a one-time run.

    Omit it to get the pipeline type's own default cadence — every ten
    minutes for most, every six hours for the context enricher — which is
    the value each of them used to apply. Send `"one_off"` explicitly to ask
    for a single run."""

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
    """Organization slug (used for Keycloak realm)"""


class PipelineMetadataParam(_PipelineMetadataParamRequired, total=False):
    """The JSON of :class:`PipelineMetadata` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool
    """Whether the pipeline is enabled. A disabled pipeline is created
    suspended and runs nothing until it is resumed."""

    max_duration_minutes: int | None
    """Wall-clock budget for one run, in minutes (1..=1440).

    Omit it — the default — to let the run's budget follow its own cadence:
    three times the schedule's interval, clamped into 15 minutes ..= 6 hours.
    Set it for the run that genuinely needs longer than its cadence suggests,
    such as a bulk ingest on a tight polling schedule."""

    schedule: str | None
    """Cron expression (5-field) or "one_off" for a one-time run.

    Omit it to get the pipeline type's own default cadence — every ten
    minutes for most, every six hours for the context enricher — which is
    the value each of them used to apply. Send `"one_off"` explicitly to ask
    for a single run."""

    trigger_immediate_run: bool
    """When true, spawn an immediate Job in addition to the CronJob on creation.
    Only meaningful for scheduled (non-one_off), enabled pipelines."""
