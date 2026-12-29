# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mirror_state_response import MirrorStateResponse
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class RegistryProxyResponse(BaseModel):
    """The `RegistryProxyResponse` object."""

    name: str
    """The upstream slug, the key of every proxy route."""

    ready: bool

    remote_url: str

    credentials_secret: str | None = None

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    message: str | None = None
    """Why the proxy is not ready, or its last status message."""

    mirror: MirrorStateResponse | None = None

    outbound_proxy_url: str | None = None

    pull_prefix: str | None = None
    """The reference prefix clients pull through, once the proxy is ready:
    `<org>.rg.<base>/<harbor>/proxy-<name>/`."""

    reference_host: str | None = None
    """Host the upstream's images are named with (`docker.io`), once the proxy is ready."""
