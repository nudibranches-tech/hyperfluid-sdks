# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AntivirusConfig(BaseModel):
    """Antivirus scanning configuration. Disabled by default; ClamAV slot for future use."""

    enabled: bool | None = None
    """Enable AV scanning. Requires `endpoint` to be set."""

    endpoint: str | None | Unset = UNSET
    """ClamAV clamd endpoint, e.g. `"tcp://clamav:3310"` or `"unix:///var/run/clamav/clamd.sock"`."""

    quarantine_prefix: str | None | Unset = UNSET
    """S3 prefix for quarantined attachments.
    Defaults to `"<destination_prefix>/quarantine/"` when not set."""
