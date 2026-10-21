# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .git_image_source import GitImageSource


@dataclasses.dataclass(kw_only=True)
class PreviewImageSourceRequest(BaseModel):
    """The `PreviewImageSourceRequest` object."""

    source: GitImageSource

    app_name: str | None | Unset = UNSET
    """Name of the app being created: the container key when
    `source.container` is not set."""
