# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowEgressRequest(BaseModel):
    """Egress an environment's head and tasks are granted **on top of** the fixed
    platform baseline (DNS, the API server, the object store, the platform
    pipeline-source list). The baseline is not editable and never appears here."""

    allowlists: list[str] | None = None
    """Names of the harbor's egress allow-lists to attach."""

    fqdns: list[str] | None = None
    """Public FQDNs the head and tasks may reach on 443 (`example.com`,
    `*.example.org`). No IP literals, no bare wildcards."""


class NextflowEgressRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`NextflowEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str]
    """Names of the harbor's egress allow-lists to attach."""

    fqdns: list[str]
    """Public FQDNs the head and tasks may reach on 443 (`example.com`,
    `*.example.org`). No IP literals, no bare wildcards."""
