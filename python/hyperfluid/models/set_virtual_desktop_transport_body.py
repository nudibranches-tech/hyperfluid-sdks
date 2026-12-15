# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .desktop_transport import DesktopTransport, DesktopTransportLiteral


@dataclasses.dataclass(kw_only=True)
class SetVirtualDesktopTransportBody(BaseModel):
    """The body of `PUT …/virtual-machines/{instance_id}/desktop-transport`."""

    reason: str | None | Unset = UNSET
    """Required, 1 to 500 characters, when the caller is not the owner
    (break-glass)."""

    transport: DesktopTransport | DesktopTransportLiteral | None | Unset = UNSET


class SetVirtualDesktopTransportBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`SetVirtualDesktopTransportBody` as a dict, keyed by its JSON names: methods take either."""

    reason: str | None
    """Required, 1 to 500 characters, when the caller is not the owner
    (break-glass)."""

    transport: DesktopTransport | DesktopTransportLiteral | None
