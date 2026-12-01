# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_client_address import SftpClientAddress


@dataclasses.dataclass(kw_only=True)
class SftpBucketView(BaseModel):
    """A bucket of the environment, as a home for an SFTP account: whether the
    SFTP front of its storage zone can check a source restriction. What the
    account form needs, readable by whoever may list the environment's SFTP
    accounts without the organization's storage settings."""

    bucket: str
    """The bucket's name in the environment (its `HFBucket` name)."""

    source_restrictions_enforceable: bool
    """Whether an account homed in this bucket may carry a source restriction:
    the create and patch routes accept one exactly when this is `true`."""

    zone_id: str
    """Catalog id of the bucket's storage zone."""

    client_address: SftpClientAddress | None = None
