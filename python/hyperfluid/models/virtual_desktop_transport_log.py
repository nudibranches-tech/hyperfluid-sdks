# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .desktop_transport import DesktopTransport


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopTransportLog(BaseModel):
    """Audit payload for a change of a desktop's transport override (ADR-0094).
    Read only since ADR-0097: nothing writes it any more.
    `None` on either side is "follow the default"."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    virtual_machine_id: UUID

    from_: DesktopTransport | None = None

    reason: str | None = None
    """The reason a break-glass holder gave. Absent for the owner."""

    to: DesktopTransport | None = None
