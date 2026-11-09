# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchVirtualMachineCrdRequestBody(BaseModel):
    """The `PatchVirtualMachineCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)."""

    remove_install_media: bool | None | Unset = UNSET
    """Set to `true` to detach the installation media of a VM installed from
    an installer image. Takes effect at the next restart."""

    running: bool | None | Unset = UNSET
    """Set to `true` to start the VM, `false` to stop it."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in CRD)."""


class PatchVirtualMachineCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchVirtualMachineCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only, not stored in CRD)."""

    remove_install_media: bool | None
    """Set to `true` to detach the installation media of a VM installed from
    an installer image. Takes effect at the next restart."""

    running: bool | None
    """Set to `true` to start the VM, `false` to stop it."""

    tags: list[str] | None
    """User-defined tags (DB-only, not stored in CRD)."""
