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
    is not editable and never appears here."""

    allowlists: list[str] | None = None
    """Names of the harbor's egress allow-lists to attach — the same named
    lists dev workstations and CI runners attach, managed on the harbor's
    allow-lists screen. At most `MAX_ALLOWLISTS_PER_WORKLOAD`."""

    fqdns: list[str] | None = None
    """Public FQDNs task pods may reach on 443 (`example.com`,
    `*.example.org`). No IP literals, no bare wildcards; at most
    `MAX_ALLOWLIST_FQDNS` entries."""

    in_cluster: list[AirflowInClusterLinkRequest] | None = None
    """Same-Harbor services task pods may reach (by kind + name)."""


class AirflowEgressRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`AirflowEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str]
    """Names of the harbor's egress allow-lists to attach — the same named
    lists dev workstations and CI runners attach, managed on the harbor's
    allow-lists screen. At most `MAX_ALLOWLISTS_PER_WORKLOAD`."""

    fqdns: list[str]
    """Public FQDNs task pods may reach on 443 (`example.com`,
    `*.example.org`). No IP literals, no bare wildcards; at most
    `MAX_ALLOWLIST_FQDNS` entries."""

    in_cluster: t.Sequence[
        AirflowInClusterLinkRequest | AirflowInClusterLinkRequestParam
    ]
    """Same-Harbor services task pods may reach (by kind + name)."""
