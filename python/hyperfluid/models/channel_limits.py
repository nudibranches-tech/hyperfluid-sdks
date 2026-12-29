# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ChannelLimits(BaseModel):
    """The limits of an organization's rule, as stored (`limits` JSONB). Each
    absent member is Bluewarp's default (1 MiB, 100 MiB, any extension)."""

    clipboard_max_bytes: int | None = None
    """Largest clipboard transfer, bytes."""

    file_extensions: list[str] | None = None
    """Allowed file extensions, lowercase, without the dot (1 to 32 entries of
    1 to 8 characters of `[a-z0-9]`). Absent: any extension. File transfer
    only: not applied to the shared folder."""

    file_max_bytes: int | None = None
    """Largest file of a file transfer, bytes. Not applied to the shared folder."""


class ChannelLimitsParam(t.TypedDict, total=False):
    """The JSON of :class:`ChannelLimits` as a dict, keyed by its JSON names: methods take either."""

    clipboard_max_bytes: int | None
    """Largest clipboard transfer, bytes."""

    file_extensions: list[str] | None
    """Allowed file extensions, lowercase, without the dot (1 to 32 entries of
    1 to 8 characters of `[a-z0-9]`). Absent: any extension. File transfer
    only: not applied to the shared folder."""

    file_max_bytes: int | None
    """Largest file of a file transfer, bytes. Not applied to the shared folder."""
