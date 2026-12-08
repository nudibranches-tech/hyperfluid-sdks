# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class VirtualMachineBootDiskPatch(BaseModel):
    """The boot disk a PATCH asks for."""

    volume_name: str | None | Unset = UNSET
    """A volume of the virtual machine's environment, or `null` for the
    built-in root disk."""


class VirtualMachineBootDiskPatchParam(t.TypedDict, total=False):
    """The JSON of :class:`VirtualMachineBootDiskPatch` as a dict, keyed by its JSON names: methods take either."""

    volume_name: str | None
    """A volume of the virtual machine's environment, or `null` for the
    built-in root disk."""
