# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .imap_transport_config import ImapTransportConfig


@dataclasses.dataclass(kw_only=True)
class InboundEmailSourceConfigImapVariant(BaseModel):
    """Poll an IMAP mailbox for new messages"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("imap_transport_config",)

    imap_transport_config: ImapTransportConfig

    transport: t.Literal["imap"] = "imap"
