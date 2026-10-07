# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ai_agent_mail_mode_dto import AiAgentMailModeDto


@dataclasses.dataclass(kw_only=True)
class AiAgentMailDto(BaseModel):
    """Mailbox configuration for the `mail` interface: one account used for both
    IMAP (inbound) and SMTP (replies).

    Every field below `mode` besides `display_name`/`allowed_senders` is
    meaningful, and accepted, **only** in `External` mode (FR6): a `Managed`
    payload need not — and, per `validate_mail`, must not — set them."""

    allowed_senders: list[str] | None = None
    """Senders the agent answers (substring/domain match against the parsed
    address). Empty = answer everyone. Both modes."""

    display_name: str | None | Unset = UNSET
    """Friendly name recipients see instead of the bare address
    (`Support Assistant <agent@example.com>`), so several agents sharing a
    domain stay distinguishable. Omit to fall back to the agent's name. Printable
    single-line text, at most 64 characters. Both modes."""

    from_address: str | None | Unset = UNSET
    """From address on replies (usually the mailbox address). External mode
    only."""

    imap_host: str | None | Unset = UNSET
    """IMAP server host (e.g. `ssl0.ovh.net`). External mode only."""

    imap_port: int | None | Unset = UNSET
    """IMAP port (993 for implicit TLS). External mode only."""

    mode: AiAgentMailModeDto | None = None

    password_secret_id: UUID | None | Unset = UNSET
    """Id of a Passe Partout secret of type `plaintext` holding the mailbox
    password. External mode only."""

    smtp_host: str | None | Unset = UNSET
    """SMTP server host (e.g. `ssl0.ovh.net`). External mode only."""

    smtp_port: int | None | Unset = UNSET
    """SMTP port (465 implicit TLS, 587 STARTTLS). External mode only."""

    use_tls: bool | None | Unset = UNSET
    """TLS on the mail connections; defaults to `true` when omitted. Disable
    only for in-cluster dev servers. External mode only — a managed payload
    must leave it unset (managed mode is always in-cluster plaintext), and
    an explicit value is rejected there like every other external-only
    field rather than silently overridden."""

    username: str | None | Unset = UNSET
    """Login for both IMAP and SMTP (usually the mailbox address). External
    mode only."""
