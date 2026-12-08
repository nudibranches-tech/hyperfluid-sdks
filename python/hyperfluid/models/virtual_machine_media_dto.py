# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualMachineMediaDto(BaseModel):
    """An ISO attached to a virtual machine as a CD-ROM (ADR-0079 D6)."""

    image_key: str
    """Object key of the ISO in that source."""

    name: str
    """Name of the entry, unique on the virtual machine; the boot-order entry
    is `media:<name>`."""

    image_source_ref: str | None = None
    """The image source the ISO is read from; absent means `default`."""


class _VirtualMachineMediaDtoParamRequired(t.TypedDict):
    image_key: str
    """Object key of the ISO in that source."""

    name: str
    """Name of the entry, unique on the virtual machine; the boot-order entry
    is `media:<name>`."""


class VirtualMachineMediaDtoParam(_VirtualMachineMediaDtoParamRequired, total=False):
    """The JSON of :class:`VirtualMachineMediaDto` as a dict, keyed by its JSON names: methods take either."""

    image_source_ref: str | None
    """The image source the ISO is read from; absent means `default`."""
