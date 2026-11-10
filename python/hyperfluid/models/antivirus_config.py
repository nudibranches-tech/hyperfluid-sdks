# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AntivirusConfig(BaseModel):
    """Antivirus scanning configuration. Disabled by default; ClamAV slot for future use."""

    enabled: bool | None = None
    """Enable AV scanning. Requires `endpoint` to be set."""

    endpoint: str | None = None
    """ClamAV clamd endpoint, e.g. `"tcp://clamav:3310"` or `"unix:///var/run/clamav/clamd.sock"`."""

    quarantine_prefix: str | None = None
    """S3 prefix for quarantined attachments.
    Defaults to `"<destination_prefix>/quarantine/"` when not set."""


class AntivirusConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`AntivirusConfig` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool
    """Enable AV scanning. Requires `endpoint` to be set."""

    endpoint: str | None
    """ClamAV clamd endpoint, e.g. `"tcp://clamav:3310"` or `"unix:///var/run/clamav/clamd.sock"`."""

    quarantine_prefix: str | None
    """S3 prefix for quarantined attachments.
    Defaults to `"<destination_prefix>/quarantine/"` when not set."""
