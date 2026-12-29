# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateVirtualMachineDesktopBody(BaseModel):
    """The channel opt-outs a desktop is created with. The
    organization's channel rule decides what a session gets; a desktop can only
    turn a channel off, for good."""

    clipboard: bool | None | Unset = UNSET
    """`false` keeps the clipboard off on this desktop whatever the
    organization allows. Absent (or `true`) follows the organization's
    channel rule. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while
    the `virtual_desktops_clipboard` security rule is off."""

    file_transfer: bool | None | Unset = UNSET
    """`false` keeps file transfer and the shared folder off on this desktop
    whatever the organization allows. Absent (or `true`) follows the
    organization's channel rule. `true` is refused with 422
    `DESKTOP_POLICY_FORBIDS` while the `virtual_desktops_file_transfer`
    security rule is off."""


class CreateVirtualMachineDesktopBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`CreateVirtualMachineDesktopBody` as a dict, keyed by its JSON names: methods take either."""

    clipboard: bool | None
    """`false` keeps the clipboard off on this desktop whatever the
    organization allows. Absent (or `true`) follows the organization's
    channel rule. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while
    the `virtual_desktops_clipboard` security rule is off."""

    file_transfer: bool | None
    """`false` keeps file transfer and the shared folder off on this desktop
    whatever the organization allows. Absent (or `true`) follows the
    organization's channel rule. `true` is refused with 422
    `DESKTOP_POLICY_FORBIDS` while the `virtual_desktops_file_transfer`
    security rule is off."""
