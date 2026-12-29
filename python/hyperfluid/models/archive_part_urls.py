# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .multipart_part_url import MultipartPartUrl


@dataclasses.dataclass(kw_only=True)
class ArchivePartUrls(BaseModel):
    """The `ArchivePartUrls` object."""

    part_urls: list[MultipartPartUrl]
    """Valid for 15 minutes, in the order asked."""
