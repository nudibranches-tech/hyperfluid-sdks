# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_storage_owner_key_revealed_log import ObjectStorageOwnerKeyRevealedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventObjectStorageOwnerKeyRevealedVariant(BaseModel):
    """A console-mediated read returned the raw value of a Ceph RGW
    tenant-owner key (a Secret-Manager entry named under
    `services/ceph/<binding>/owner/` or tagged `ceph-harbor-owner-user`, by
    `harbor_binding_reconciler.rs`'s `publish_owner_credentials_to_console`).
    The only observability left once that credential leaves Secret Manager —
    see `handlers::secrets::read_secret_value`. Recorded through the acked
    emitter: a reveal that cannot be recorded is refused."""

    data: ObjectStorageOwnerKeyRevealedLog

    type: t.Literal["object_storage_owner_key_revealed"] = (
        "object_storage_owner_key_revealed"
    )
