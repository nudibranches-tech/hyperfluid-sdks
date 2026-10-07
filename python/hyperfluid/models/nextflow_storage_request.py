# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class NextflowStorageRequest(BaseModel):
    """The environment's shared work volume (ADR-0050 §2). Omitted fields resolve
    to the platform defaults."""

    size: str | None | Unset = UNSET
    """Requested size of the work volume, as a Kubernetes quantity (`500Gi`).
    May grow; a PATCH that would shrink it is refused with a 400."""

    storage_class_name: str | None | Unset = UNSET
    """`ReadWriteMany` StorageClass. Immutable once bound: a PATCH that would
    change it away from an already-set value is refused with a 400."""
