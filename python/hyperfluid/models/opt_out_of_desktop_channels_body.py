# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OptOutOfDesktopChannelsBody(BaseModel):
    """The body of `PATCH …/virtual-machines/{instance_id}/desktop/channels`: the
    channels to turn off on this desktop, for good. `false` is the only value
    a member takes; at least one member is needed."""

    clipboard: bool | None = None
    """`false`: no clipboard on this desktop, whatever the organization allows."""

    file_transfer: bool | None = None
    """`false`: no file transfer and no shared folder on this desktop, whatever
    the organization allows."""


class OptOutOfDesktopChannelsBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`OptOutOfDesktopChannelsBody` as a dict, keyed by its JSON names: methods take either."""

    clipboard: bool
    """`false`: no clipboard on this desktop, whatever the organization allows."""

    file_transfer: bool
    """`false`: no file transfer and no shared folder on this desktop, whatever
    the organization allows."""
