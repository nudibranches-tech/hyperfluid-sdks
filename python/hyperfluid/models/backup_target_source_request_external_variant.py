# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BackupTargetSourceRequestExternalVariant(BaseModel):
    """Caller supplies a fully-formed S3 endpoint and pre-existing
    control-plane secrets. Used for external backends (AWS, etc.)."""

    access_key_secret_name: str
    """Name of the control-plane secret holding the S3 access key id."""

    destination_path: str
    """Bucket + prefix (e.g. "s3://backups/")."""

    endpoint_url: str
    """S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com")."""

    mode: t.Literal["external"] = "external"

    secret_access_key_secret_name: str
    """Name of the control-plane secret holding the S3 secret access key."""


class BackupTargetSourceRequestExternalVariantParam(t.TypedDict):
    """The JSON of :class:`BackupTargetSourceRequestExternalVariant` as a dict, keyed by its JSON names: methods take either."""

    access_key_secret_name: str
    """Name of the control-plane secret holding the S3 access key id."""

    destination_path: str
    """Bucket + prefix (e.g. "s3://backups/")."""

    endpoint_url: str
    """S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com")."""

    mode: t.Literal["external"]

    secret_access_key_secret_name: str
    """Name of the control-plane secret holding the S3 secret access key."""
