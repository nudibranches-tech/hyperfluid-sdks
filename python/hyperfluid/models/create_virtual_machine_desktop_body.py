# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateVirtualMachineDesktopBody(BaseModel):
    """The channels a desktop is created with. Both are off unless the
    organization's matching security rule allows them and the caller asks."""

    clipboard: bool | None | Unset = UNSET
    """Clipboard redirection between the browser and the desktop. Absent is
    off. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while the
    `virtual_desktops_clipboard` rule is off."""

    file_transfer: bool | None | Unset = UNSET
    """File transfer between the browser and the desktop. Absent is off.
    `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while the
    `virtual_desktops_file_transfer` rule is off."""


class CreateVirtualMachineDesktopBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`CreateVirtualMachineDesktopBody` as a dict, keyed by its JSON names: methods take either."""

    clipboard: bool | None
    """Clipboard redirection between the browser and the desktop. Absent is
    off. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while the
    `virtual_desktops_clipboard` rule is off."""

    file_transfer: bool | None
    """File transfer between the browser and the desktop. Absent is off.
    `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while the
    `virtual_desktops_file_transfer` rule is off."""
