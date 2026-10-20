# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .image_source_error import ImageSourceError
    from .resolved_image import ResolvedImage
    from .tag_report import TagReport


@dataclasses.dataclass(kw_only=True)
class PreviewImageSourceResponse(BaseModel):
    """What the source would deploy now, or why it cannot."""

    containers: list[str]
    """Container keys found in the file, for the "Container in file" picker."""

    ok: bool

    commit_author: str | None = None

    commit_message: str | None = None

    error: ImageSourceError | None = None

    image: ResolvedImage | None = None

    resolved_ref: str | None = None

    revision: str | None = None

    tags: TagReport | None = None
