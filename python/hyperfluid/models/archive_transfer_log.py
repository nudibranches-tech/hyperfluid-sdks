# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .archive_transfer_action import ArchiveTransferAction


@dataclasses.dataclass(kw_only=True)
class ArchiveTransferLog(BaseModel):
    """An archive transfer of a bucket. It never carries an object key."""

    action: ArchiveTransferAction

    actor: str
    """The principal behind the transfer as `<kind>:<console id>`
    (`user:<uuid>`, `service_account:<uuid>`), as `VolumeLifecycleLog.actor`."""

    bucket_name: str
    """The bucket the transfer exports from or imports into."""

    destination_is_transit: bool
    """Whether the archive object lives in the environment's transit bucket."""

    harbor_id: UUID

    operation_id: UUID

    organization_id: UUID

    entry_count: int | None = None
    """The number of entries the transfer names, when it names them (a
    selection); absent for a prefix or a whole bucket."""
