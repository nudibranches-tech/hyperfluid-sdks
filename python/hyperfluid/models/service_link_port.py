# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceLinkPort(BaseModel):
    """A `(port, protocol)` pair a link opens on its target. `protocol` is the L4
    protocol spelled as Kubernetes does — `TCP`, `UDP`, or `SCTP`."""

    port: int

    protocol: str


class ServiceLinkPortParam(t.TypedDict):
    """The JSON of :class:`ServiceLinkPort` as a dict, keyed by its JSON names: methods take either."""

    port: int

    protocol: str
