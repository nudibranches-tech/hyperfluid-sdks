# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .external_network_attachment import (
        ExternalNetworkAttachment,
        ExternalNetworkAttachmentParam,
    )


@dataclasses.dataclass(kw_only=True)
class ContainerAppNetworkInput(BaseModel):
    """The `network` object of a create or patch request. Only the external
    networks live here; the other network fields of the request stay flat."""

    external_networks: (
        t.Sequence[ExternalNetworkAttachment | ExternalNetworkAttachmentParam]
        | None
        | Unset
    ) = UNSET
    """The external networks (ADR-0093) the app is attached to, with the
    destinations of each it may reach. Needs `external_network:attach` on
    the environment whenever it is set or changed. On create, absent or
    empty means none. On patch, absent leaves the attachments untouched and
    an empty list detaches every network. Refused with 422
    `EXTERNAL_NETWORK_NOT_FOUND`, `EXTERNAL_NETWORK_NOT_ALLOWED`,
    `EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED`, `EXTERNAL_NETWORK_DUPLICATE`
    or `EXTERNAL_NETWORK_REQUIRES_KATA`."""


class ContainerAppNetworkInputParam(t.TypedDict, total=False):
    """The JSON of :class:`ContainerAppNetworkInput` as a dict, keyed by its JSON names: methods take either."""

    external_networks: (
        t.Sequence[ExternalNetworkAttachment | ExternalNetworkAttachmentParam] | None
    )
    """The external networks (ADR-0093) the app is attached to, with the
    destinations of each it may reach. Needs `external_network:attach` on
    the environment whenever it is set or changed. On create, absent or
    empty means none. On patch, absent leaves the attachments untouched and
    an empty list detaches every network. Refused with 422
    `EXTERNAL_NETWORK_NOT_FOUND`, `EXTERNAL_NETWORK_NOT_ALLOWED`,
    `EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED`, `EXTERNAL_NETWORK_DUPLICATE`
    or `EXTERNAL_NETWORK_REQUIRES_KATA`."""
