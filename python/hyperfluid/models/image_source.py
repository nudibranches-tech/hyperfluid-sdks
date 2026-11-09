# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .git_image_source import GitImageSource, GitImageSourceParam


@dataclasses.dataclass(kw_only=True)
class ImageSource(BaseModel):
    """Where a `ContainerApp`'s main image comes from when it is not set literally
    in `spec.image`."""

    git: GitImageSource


class ImageSourceParam(t.TypedDict):
    """The JSON of :class:`ImageSource` as a dict, keyed by its JSON names: methods take either."""

    git: GitImageSource | GitImageSourceParam
