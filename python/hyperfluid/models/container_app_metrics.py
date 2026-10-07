# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ContainerAppMetrics(BaseModel):
    """Where a `ContainerApp` serves its Prometheus metrics."""

    port: str
    """Name of the `network.ports` entry serving the metrics endpoint
    (e.g. `metrics`). Must be a declared port; the operator resolves it to
    the container port number."""

    path: str | None | Unset = UNSET
    """HTTP path of the metrics endpoint. Absent means `/metrics`; the default
    is resolved by the operator at reconcile time and never written into the
    spec, so it can change without leaving existing apps frozen on the old
    value. Must start with `/` and contain no whitespace."""
