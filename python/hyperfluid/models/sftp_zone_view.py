# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_client_address import SftpClientAddress
    from .sftp_condition_view import SftpConditionView
    from .sftp_exposure import SftpExposure


@dataclasses.dataclass(kw_only=True)
class SftpZoneView(BaseModel):
    """A storage zone's SFTP front."""

    conditions: list[SftpConditionView]
    """`SftpReady` and `SftpExposed`, when the operator has set them."""

    downloads_need_small_reads: bool
    """Whether the partner's client must pin 32 KiB reads (`sftp -B 32768`):
    an SFTP s0 below 0.8.0 stalls a download past about 25 MB at OpenSSH's
    default read size. True while the operator has not stamped the zone's
    SFTP release (`status.sftpRelease`), since the console cannot tell."""

    enabled: bool
    """Whether SFTP is on for this zone. Follows the organization's feature;
    `false` until the console's feature sync has reached the zone."""

    host_key_fingerprints: list[str]
    """`SHA256:…` host-key fingerprints, for partners to pin."""

    host_keys_scannable: bool
    """Whether `ssh-keyscan` reads this zone's host keys: an SFTP s0 below
    0.8.0 closes its connection before sending one. False while the
    release is not stamped."""

    source_restrictions_enforceable: bool
    """Whether an account of this zone may carry a source restriction: only
    when the published mode is `preserved` or `proxy_protocol`."""

    zone_id: str
    """Catalog id of the storage zone (`default` for the primary)."""

    client_address: SftpClientAddress | None = None

    endpoint: str | None = None
    """Public `sftp://host:port`, once the front is published."""

    exposure: SftpExposure | None = None

    internal_endpoint: str | None = None
    """In-cluster `host:port`, while SFTP is on."""

    public_port: int | None = None
    """The port allocated on the SFTP gateway, while the exposure exists."""
