# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class VirtualMachineResourcesPatch(BaseModel):
    """The hardware a PATCH changes; an absent field keeps the spec's value."""

    cpu: str | None | Unset = UNSET
    """Whole vCPUs, e.g. `"4"`."""

    disk: str | None | Unset = UNSET
    """Root disk size, e.g. `"80Gi"`; never below the size the guest booted with."""

    memory: str | None | Unset = UNSET
    """Guest memory, e.g. `"8Gi"` (`Ki`, `Mi`, `Gi`, `Ti`)."""


class VirtualMachineResourcesPatchParam(t.TypedDict, total=False):
    """The JSON of :class:`VirtualMachineResourcesPatch` as a dict, keyed by its JSON names: methods take either."""

    cpu: str | None
    """Whole vCPUs, e.g. `"4"`."""

    disk: str | None
    """Root disk size, e.g. `"80Gi"`; never below the size the guest booted with."""

    memory: str | None
    """Guest memory, e.g. `"8Gi"` (`Ki`, `Mi`, `Gi`, `Ti`)."""
