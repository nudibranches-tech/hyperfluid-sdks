# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerAppMetrics(BaseModel):
    """Where a `ContainerApp` serves its Prometheus metrics."""

    port: str
    """Name of the `network.ports` entry serving the metrics endpoint
    (e.g. `metrics`). Must be a declared port; the platform resolves it to
    the container port number."""

    path: str | None = None
    """HTTP path of the metrics endpoint. Absent means `/metrics`. Must start with `/` and contain
    no whitespace."""


class _ContainerAppMetricsParamRequired(t.TypedDict):
    port: str
    """Name of the `network.ports` entry serving the metrics endpoint
    (e.g. `metrics`). Must be a declared port; the platform resolves it to
    the container port number."""


class ContainerAppMetricsParam(_ContainerAppMetricsParamRequired, total=False):
    """The JSON of :class:`ContainerAppMetrics` as a dict, keyed by its JSON names: methods take either."""

    path: str | None
    """HTTP path of the metrics endpoint. Absent means `/metrics`. Must start with `/` and contain
    no whitespace."""
