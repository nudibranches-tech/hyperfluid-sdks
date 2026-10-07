# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef


@dataclasses.dataclass(kw_only=True)
class UpdateGDriveSourceConfig(BaseModel):
    """[`GDriveSourceConfig`], loosened for an update: the credential pair is
    optional (omit both to keep the existing one) instead of exactly one being
    required."""

    service_account_email: str
    """Service account email for GDrive connector authentication"""

    prefix: str | None | Unset = UNSET
    """Optional folder prefix within the bucket"""

    private_key: str | None | Unset = UNSET
    """A new private key, as a literal PEM. Mutually exclusive with
    `private_key_secret`; omit both to keep the key this connector already
    has."""

    private_key_secret: SecretRef | None | Unset = UNSET

    shared_drive_id: str | None | Unset = UNSET
