# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .antivirus_config import AntivirusConfig
    from .email_auth_policy import EmailAuthPolicy


@dataclasses.dataclass(kw_only=True)
class InboundEmailSecurityConfig(BaseModel):
    """Security policy applied to every email, regardless of transport.
    Verdicts from SPF/DKIM/DMARC are always surfaced in attachment metadata so downstream
    consumers can apply their own policy on top of whatever the pipeline enforces."""

    allowed_content_types: list[str] | None | Unset = UNSET
    """If set, only these MIME content-types are accepted.
    Takes precedence over `blocked_content_types`."""

    antivirus: AntivirusConfig | None = None

    auth_policy: EmailAuthPolicy | None = None

    blocked_content_types: list[str] | None = None
    """MIME content-types that are always rejected (e.g. `["application/x-msdownload"]`).
    Matched as a prefix so `"application/x-"` blocks all `application/x-*` types."""

    max_attachment_bytes: int | None | Unset = UNSET
    """Maximum size in bytes for a single attachment. `null` = unlimited."""

    max_email_bytes: int | None | Unset = UNSET
    """Maximum total raw email size in bytes. `null` = unlimited."""
