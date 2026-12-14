# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SettingsChange(BaseModel):
    """One field a save changed: `model`, from `claude-sonnet-4-5` to `claude-sonnet-5-5`."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    field: str
    """A key of [`rule`]."""

    from_: str | None = None

    to: str | None = None
