# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalogue_mode import CatalogueMode
    from .volume_backend_default import VolumeBackendDefault
    from .volume_backend_view import VolumeBackendView


@dataclasses.dataclass(kw_only=True)
class VolumeBackendListing(BaseModel):
    """What `GET …/volume-backends` answers."""

    catalogue: CatalogueMode

    items: list[VolumeBackendView]
    """The backends granted to the organization (in the harbor, when one is
    named) that fit the product (any product when none is named), by id."""

    default: VolumeBackendDefault | None = None
