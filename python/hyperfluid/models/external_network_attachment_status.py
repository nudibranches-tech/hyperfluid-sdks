# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_network_pod_address import ExternalNetworkPodAddress


@dataclasses.dataclass(kw_only=True)
class ExternalNetworkAttachmentStatus(BaseModel):
    """Observed state of one attachment (`status.externalNetworks[]`), written by
    the platform only."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "rules_digest": "rulesDigest",
    }

    network: str

    conditions: list[dict[str, t.Any]] | None = None
    """`Attached`: whether the app is attached to the network. Its reason says why it is not, such
    as `NetworkNotFound`, `EnvironmentNotAllowed`, `DestinationNotOffered` or `RangeExhausted`."""

    pods: list[ExternalNetworkPodAddress] | None = None
    """Pods holding an address, as the agent's leases report."""

    range: str | None = None
    """The CIDR carved for the app. Absent until an allocation exists."""

    rules_digest: str | None = None
    """Digest of the rules rendered in the NAD (`sha256:<hex>`)."""
