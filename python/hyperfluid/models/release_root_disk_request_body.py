# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ReleaseRootDiskRequestBody(BaseModel):
    """The `ReleaseRootDiskRequestBody` object."""

    volume_name: str
    """Name of the volume the root disk becomes: a lowercase DNS-1123 label of
    1 to 57 characters, unique in the environment, not starting with `vm-`
    or `hfvol-`."""

    description: str | None | Unset = UNSET
    """Optional description of the volume, at most 500 characters."""


class _ReleaseRootDiskRequestBodyParamRequired(t.TypedDict):
    volume_name: str
    """Name of the volume the root disk becomes: a lowercase DNS-1123 label of
    1 to 57 characters, unique in the environment, not starting with `vm-`
    or `hfvol-`."""


class ReleaseRootDiskRequestBodyParam(
    _ReleaseRootDiskRequestBodyParamRequired, total=False
):
    """The JSON of :class:`ReleaseRootDiskRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description of the volume, at most 500 characters."""
