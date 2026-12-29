# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .mirror_body import MirrorBody, MirrorBodyParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateRegistryProxyRequestBody(BaseModel):
    """The `CreateRegistryProxyRequestBody` object."""

    name: str
    """Slug of the upstream within this registry (`dockerhub`, `ghcr`): the
    proxy is served under `…/proxy-<name>/`. Lowercase DNS label, at most 32
    characters, immutable."""

    remote_url: str
    """`https://` URL of the upstream registry API (`https://registry-1.docker.io`)."""

    credentials_secret: str | None | Unset = UNSET
    """Name of a secret of the organization's secret manager holding the
    upstream credentials: a `json` secret `{"username": …, "password": …}`.
    The caller must be allowed to read it, and the upstream must be
    `https://`. Absent: anonymous pulls."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    mirror: MirrorBody | MirrorBodyParam | None | Unset = UNSET

    outbound_no_proxy: str | None | Unset = UNSET

    outbound_proxy_url: str | None | Unset = UNSET
    """The site's outbound HTTP proxy, `http(s)://host:port`, no credentials."""


class _CreateRegistryProxyRequestBodyParamRequired(t.TypedDict):
    name: str
    """Slug of the upstream within this registry (`dockerhub`, `ghcr`): the
    proxy is served under `…/proxy-<name>/`. Lowercase DNS label, at most 32
    characters, immutable."""

    remote_url: str
    """`https://` URL of the upstream registry API (`https://registry-1.docker.io`)."""


class CreateRegistryProxyRequestBodyParam(
    _CreateRegistryProxyRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateRegistryProxyRequestBody` as a dict, keyed by its JSON names: methods take either."""

    credentials_secret: str | None
    """Name of a secret of the organization's secret manager holding the
    upstream credentials: a `json` secret `{"username": …, "password": …}`.
    The caller must be allowed to read it, and the upstream must be
    `https://`. Absent: anonymous pulls."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    mirror: MirrorBody | MirrorBodyParam | None

    outbound_no_proxy: str | None

    outbound_proxy_url: str | None
    """The site's outbound HTTP proxy, `http(s)://host:port`, no credentials."""
