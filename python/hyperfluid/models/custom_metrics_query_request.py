# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .metrics_range import MetricsRange, MetricsRangeLiteral


@dataclasses.dataclass(kw_only=True)
class CustomMetricsQueryRequest(BaseModel):
    """Body of a custom-metrics query."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    query: str
    """A PromQL expression, at most 2000 characters. Every series selector in
    it is confined, server-side, to this app's own series."""

    from_: datetime | None | Unset = UNSET
    """Start of an explicit window, RFC 3339. Given with `to`."""

    range: MetricsRange | MetricsRangeLiteral | None | Unset = UNSET

    to: datetime | None | Unset = UNSET
    """End of an explicit window, RFC 3339, after `from`. The window is fitted
    (read up to now, its newest 30 days, at least one step) and echoed."""


class _CustomMetricsQueryRequestParamRequired(t.TypedDict):
    query: str


_CustomMetricsQueryRequestParamOptional = t.TypedDict(
    "_CustomMetricsQueryRequestParamOptional",
    {
        "from": "datetime | None",
        "range": "MetricsRange | MetricsRangeLiteral | None",
        "to": "datetime | None",
    },
    total=False,
)


class CustomMetricsQueryRequestParam(
    _CustomMetricsQueryRequestParamRequired, _CustomMetricsQueryRequestParamOptional
):
    """The JSON of :class:`CustomMetricsQueryRequest` as a dict, keyed by its JSON names: methods take either."""
