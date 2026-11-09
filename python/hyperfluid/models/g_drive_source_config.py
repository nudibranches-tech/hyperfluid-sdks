# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class GDriveSourceConfig(BaseModel):
    """GDrive source configuration"""

    service_account_email: str
    """Service account email for GDrive connector authentication"""

    prefix: str | None = None
    """Optional folder prefix within the bucket"""

    private_key: str | None = None
    """The service account's PEM-encoded private key, as a literal.

    Optional since #4002: a caller may send `private_key_secret` instead, and
    exactly one of the two is required. It stays a plain string so every
    client written before the secret form keeps working unchanged — and it
    remains the only form an already-created pipeline has."""

    private_key_secret: SecretRef | None = None

    shared_drive_id: str | None = None


class _GDriveSourceConfigParamRequired(t.TypedDict):
    service_account_email: str
    """Service account email for GDrive connector authentication"""


class GDriveSourceConfigParam(_GDriveSourceConfigParamRequired, total=False):
    """The JSON of :class:`GDriveSourceConfig` as a dict, keyed by its JSON names: methods take either."""

    prefix: str | None
    """Optional folder prefix within the bucket"""

    private_key: str | None
    """The service account's PEM-encoded private key, as a literal.

    Optional since #4002: a caller may send `private_key_secret` instead, and
    exactly one of the two is required. It stays a plain string so every
    client written before the secret form keeps working unchanged — and it
    remains the only form an already-created pipeline has."""

    private_key_secret: SecretRef | SecretRefParam | None

    shared_drive_id: str | None
