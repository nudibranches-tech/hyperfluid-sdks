# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .extension_phase import ExtensionPhase


@dataclasses.dataclass(kw_only=True)
class ExtensionStatus(BaseModel):
    """The observed state of one extension."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "available_version": "availableVersion",
        "installed_version": "installedVersion",
    }

    name: str

    phase: ExtensionPhase

    available_version: str | None = None
    """Default version the running image ships."""

    installed_version: str | None = None
    """Version installed in the database right now."""

    message: str | None = None
    """Reason, for `failed`."""
