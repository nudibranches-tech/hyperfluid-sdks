# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockInternetExposureRequestBody(BaseModel):
    """The `UpdateDataDockInternetExposureRequestBody` object."""

    expose_to_internet: bool
    """`false` prunes the public Trino Ingress: the URL the console and
    `hfctl data-docks connect` hand out is cleared on the operator's next
    reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no
    longer reach the coordinator from outside the cluster — Bifrost and every
    in-cluster consumer are unaffected, they use the Service address. `true`
    restores it."""


class UpdateDataDockInternetExposureRequestBodyParam(t.TypedDict):
    """The JSON of :class:`UpdateDataDockInternetExposureRequestBody` as a dict, keyed by its JSON names: methods take either."""

    expose_to_internet: bool
    """`false` prunes the public Trino Ingress: the URL the console and
    `hfctl data-docks connect` hand out is cleared on the operator's next
    reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no
    longer reach the coordinator from outside the cluster — Bifrost and every
    in-cluster consumer are unaffected, they use the Service address. `true`
    restores it."""
