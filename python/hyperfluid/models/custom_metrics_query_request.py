# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metrics_range import MetricsRange, MetricsRangeLiteral


@dataclasses.dataclass(kw_only=True)
class CustomMetricsQueryRequest(BaseModel):
    """Body of a custom-metrics query."""

    query: str
    """A PromQL expression, at most 2000 characters. Every series selector in
    it is confined, server-side, to this app's own series."""

    range: MetricsRange | MetricsRangeLiteral


class CustomMetricsQueryRequestParam(t.TypedDict):
    """The JSON of :class:`CustomMetricsQueryRequest` as a dict, keyed by its JSON names: methods take either."""

    query: str
    """A PromQL expression, at most 2000 characters. Every series selector in
    it is confined, server-side, to this app's own series."""

    range: MetricsRange | MetricsRangeLiteral
