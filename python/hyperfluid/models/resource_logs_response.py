# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .histogram_bucket_dto import HistogramBucketDto
    from .log_entry_dto import LogEntryDto
    from .log_source_dto import LogSourceDto
    from .logs_parts_dto import LogsPartsDto
    from .metrics_range import MetricsRange


@dataclasses.dataclass(kw_only=True)
class ResourceLogsResponse(BaseModel):
    """The `ResourceLogsResponse` object."""

    end: int

    entries: list[LogEntryDto]
    """Log entries, newest first."""

    histogram: list[HistogramBucketDto]
    """Volume-over-time histogram buckets, ascending by time — for the bar
    chart above the entries. Reflects the active search/level/pod/container
    filters and the query window. Best-effort: empty when the facet query
    returned nothing or failed."""

    limit: int
    """Effective (clamped) entry cap applied to this query."""

    range: MetricsRange

    resource_id: str

    resource_type: str

    sources: list[LogSourceDto]
    """Distinct (pod, container) sources present in scope, most active first —
    for the UI source filter. Best-effort: empty when the facet query
    returned nothing or failed."""

    start: int

    truncated: bool
    """True when the backend returned `limit` entries — older matching
    entries likely exist beyond the cap."""

    parts: LogsPartsDto | None = None
