# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_port import ServiceLinkPort
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class DeclaredLink(BaseModel):
    """A ServiceLink edge, as surfaced on a workload's declared network view."""

    name: str

    peer_kind: WorkloadKind

    peer_name: str

    ports: list[ServiceLinkPort]

    ready: bool
