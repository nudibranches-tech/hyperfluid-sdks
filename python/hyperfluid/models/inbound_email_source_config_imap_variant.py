# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class InboundEmailSourceConfigImapVariant(BaseModel):
    """Poll an IMAP mailbox for new messages"""

    folder: str
    """IMAP folder to poll (e.g. "INBOX")"""

    host: str
    """IMAP server host"""

    port: int
    """IMAP server port (usually 993 for SSL/TLS)"""

    username: str
    """IMAP username"""

    transport: t.Literal["imap"] = "imap"

    ca_cert: str | None = None
    """Optional PEM-encoded CA certificate for TLS verification"""

    catch_all: bool | None = None
    """Whether to process all messages (true) or only those with attachments (false)"""

    password: str | None = None
    """The mailbox password, as a literal.

    Optional since #4237: a caller may send `password_secret` instead, and
    exactly one of the two is required. It stays a plain string so every
    client written before the secret form keeps working unchanged — and it
    remains the only form an already-created connector has."""

    password_secret: SecretRef | None = None

    use_tls: bool | None = None
    """Use TLS (default: true). Set to false for plain IMAP, e.g. local dev without certs."""


class _InboundEmailSourceConfigImapVariantParamRequired(t.TypedDict):
    folder: str
    """IMAP folder to poll (e.g. "INBOX")"""

    host: str
    """IMAP server host"""

    port: int
    """IMAP server port (usually 993 for SSL/TLS)"""

    username: str
    """IMAP username"""

    transport: t.Literal["imap"]


class InboundEmailSourceConfigImapVariantParam(
    _InboundEmailSourceConfigImapVariantParamRequired, total=False
):
    """The JSON of :class:`InboundEmailSourceConfigImapVariant` as a dict, keyed by its JSON names: methods take either."""

    ca_cert: str | None
    """Optional PEM-encoded CA certificate for TLS verification"""

    catch_all: bool
    """Whether to process all messages (true) or only those with attachments (false)"""

    password: str | None
    """The mailbox password, as a literal.

    Optional since #4237: a caller may send `password_secret` instead, and
    exactly one of the two is required. It stays a plain string so every
    client written before the secret form keeps working unchanged — and it
    remains the only form an already-created connector has."""

    password_secret: SecretRef | SecretRefParam | None

    use_tls: bool
    """Use TLS (default: true). Set to false for plain IMAP, e.g. local dev without certs."""
