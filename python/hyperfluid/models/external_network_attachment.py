# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExternalNetworkAttachment(BaseModel):
    """One attachment of a container app to an external network
    (`spec.network.externalNetworks[]`). Absent or empty list means none."""

    network: str
    """`metadata.name` of the `ExternalNetwork`."""

    destinations: list[str] | None = None
    """Names of the destinations of that network the app may reach. Absent or
    empty: none, the app gets an address and reaches nothing.
    Distinct: a list set, enforced by the apiserver at no CEL cost."""


class _ExternalNetworkAttachmentParamRequired(t.TypedDict):
    network: str
    """`metadata.name` of the `ExternalNetwork`."""


class ExternalNetworkAttachmentParam(
    _ExternalNetworkAttachmentParamRequired, total=False
):
    """The JSON of :class:`ExternalNetworkAttachment` as a dict, keyed by its JSON names: methods take either."""

    destinations: list[str]
    """Names of the destinations of that network the app may reach. Absent or
    empty: none, the app gets an address and reaches nothing.
    Distinct: a list set, enforced by the apiserver at no CEL cost."""
