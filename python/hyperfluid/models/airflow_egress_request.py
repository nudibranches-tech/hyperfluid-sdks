# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_egress_host_request import (
        AirflowEgressHostRequest,
        AirflowEgressHostRequestParam,
    )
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

    hosts: list[AirflowEgressHostRequest] | None = None
    """Public hosts task pods may reach on explicit TCP ports (1 to 5 per
    host, at most `MAX_EGRESS_HOSTS` hosts). Each entry is refused with
    `400 egress host refused: `` when its host is not public, names a
    cluster service or a wildcard-IP DNS service, or a port is one of the
    abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and
    why).

    On a `PATCH`, **absent keeps** the environment's current entries (a
    client that predates the field never clears them) and `[]` clears them.
    On a create, absent means none."""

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

    hosts: t.Sequence[AirflowEgressHostRequest | AirflowEgressHostRequestParam] | None
    """Public hosts task pods may reach on explicit TCP ports (1 to 5 per
    host, at most `MAX_EGRESS_HOSTS` hosts). Each entry is refused with
    `400 egress host refused: `` when its host is not public, names a
    cluster service or a wildcard-IP DNS service, or a port is one of the
    abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and
    why).

    On a `PATCH`, **absent keeps** the environment's current entries (a
    client that predates the field never clears them) and `[]` clears them.
    On a create, absent means none."""

    in_cluster: t.Sequence[
        AirflowInClusterLinkRequest | AirflowInClusterLinkRequestParam
    ]
    """Same-Harbor services task pods may reach (by kind + name)."""
