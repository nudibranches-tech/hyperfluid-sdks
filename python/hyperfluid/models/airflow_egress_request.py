# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_in_cluster_link_request import (
        AirflowInClusterLinkRequest,
        AirflowInClusterLinkRequestParam,
    )


@dataclasses.dataclass(kw_only=True)
class AirflowEgressRequest(BaseModel):
    """Egress an environment's task pods are granted **on top of** the fixed
    platform baseline (Execution API, object store, Bifrost, DNS). The baseline
    is not editable and never appears here. No host is named: what task pods
    reach outside the cluster is the items of the attached egress lists."""

    allowlists: list[str] | None = None
    """Names of the environment's egress lists to attach — the same lists
    every other workload of the environment attaches."""

    in_cluster: list[AirflowInClusterLinkRequest] | None = None
    """Same-Harbor services task pods may reach (by kind + name)."""


class AirflowEgressRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`AirflowEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str]
    """Names of the environment's egress lists to attach — the same lists
    every other workload of the environment attaches."""

    in_cluster: t.Sequence[
        AirflowInClusterLinkRequest | AirflowInClusterLinkRequestParam
    ]
    """Same-Harbor services task pods may reach (by kind + name)."""
