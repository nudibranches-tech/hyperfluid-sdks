# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HistogramBucketDto(BaseModel):
    """A single volume-histogram bucket — a line count for one fixed time bucket.
    Powers the logs explorer's volume-over-time bar chart above the entries
    (ADR-0020). Unlike the sources facet, the histogram DOES reflect the active
    search/level/pod/container filters and the query window."""

    count: int
    """Number of matching log lines in this bucket."""

    ts: int
    """Bucket start (unix epoch seconds)."""
