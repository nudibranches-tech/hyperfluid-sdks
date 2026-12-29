# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_storage_owner_key_revealed_log import ObjectStorageOwnerKeyRevealedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventObjectStorageOwnerKeyRevealedVariant(BaseModel):
    """The raw value of an object-storage owner key was read through the console. A reveal that
    cannot be recorded is refused."""

    data: ObjectStorageOwnerKeyRevealedLog

    type: t.Literal["object_storage_owner_key_revealed"] = (
        "object_storage_owner_key_revealed"
    )
