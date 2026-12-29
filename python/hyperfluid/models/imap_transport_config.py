# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef


@dataclasses.dataclass(kw_only=True)
class ImapTransportConfig(BaseModel):
    """IMAP transport configuration (used within InboundEmailSourceConfig)"""

    folder: str
    """IMAP folder to poll (e.g. "INBOX")"""

    host: str
    """IMAP server host"""

    port: int
    """IMAP server port (usually 993 for SSL/TLS)"""

    username: str
    """IMAP username"""

    ca_cert: str | None = None
    """Optional PEM-encoded CA certificate for TLS verification"""

    catch_all: bool | None = None
    """Whether to process all messages (true) or only those with attachments (false)"""

    password: str | None = None
    """The mailbox password, as a literal."""

    password_secret: SecretRef | None = None

    use_tls: bool | None = None
    """Use TLS (default: true). Set to false for plain IMAP, e.g. local dev without certs."""
