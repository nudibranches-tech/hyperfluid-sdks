# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .transit_unavailable_reason import TransitUnavailableReason


@dataclasses.dataclass(kw_only=True)
class ArchiveTransitInfo(BaseModel):
    """Whether transfers of this bucket can use the environment's transit space,
    and its windows. The transit bucket's name is not a
    field: it is the platform's to pick."""

    available: bool

    max_source_bytes: int
    """The source bytes one export may read."""

    max_upload_bytes: int
    """The size of one transit upload."""

    retention_hours: int
    """How long a completed transit export can be downloaded."""

    unavailable_reason: TransitUnavailableReason | None = None
