# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowStorageRequest(BaseModel):
    """The environment's shared work volume (ADR-0050 §2). Omitted fields resolve
    to the platform defaults."""

    size: str | None = None
    """Requested size of the work volume, as a Kubernetes quantity (`500Gi`).
    May grow; a PATCH that would shrink it is refused with a 400."""

    storage_class_name: str | None = None
    """`ReadWriteMany` StorageClass. Immutable once bound: a PATCH that would
    change it away from an already-set value is refused with a 400."""


class NextflowStorageRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`NextflowStorageRequest` as a dict, keyed by its JSON names: methods take either."""

    size: str | None
    """Requested size of the work volume, as a Kubernetes quantity (`500Gi`).
    May grow; a PATCH that would shrink it is refused with a 400."""

    storage_class_name: str | None
    """`ReadWriteMany` StorageClass. Immutable once bound: a PATCH that would
    change it away from an already-set value is refused with a 400."""
