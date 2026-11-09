# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class UpdateGDriveSourceConfig(BaseModel):
    """[`GDriveSourceConfig`], loosened for an update: the credential pair is
    optional (omit both to keep the existing one) instead of exactly one being
    required."""

    service_account_email: str
    """Service account email for GDrive connector authentication"""

    prefix: str | None = None
    """Optional folder prefix within the bucket"""

    private_key: str | None = None
    """A new private key, as a literal PEM. Mutually exclusive with
    `private_key_secret`; omit both to keep the key this connector already
    has."""

    private_key_secret: SecretRef | None = None

    shared_drive_id: str | None = None


class _UpdateGDriveSourceConfigParamRequired(t.TypedDict):
    service_account_email: str
    """Service account email for GDrive connector authentication"""


class UpdateGDriveSourceConfigParam(
    _UpdateGDriveSourceConfigParamRequired, total=False
):
    """The JSON of :class:`UpdateGDriveSourceConfig` as a dict, keyed by its JSON names: methods take either."""

    prefix: str | None
    """Optional folder prefix within the bucket"""

    private_key: str | None
    """A new private key, as a literal PEM. Mutually exclusive with
    `private_key_secret`; omit both to keep the key this connector already
    has."""

    private_key_secret: SecretRef | SecretRefParam | None

    shared_drive_id: str | None
