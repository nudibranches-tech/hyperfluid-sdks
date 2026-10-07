# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartPatchVariant(BaseModel):
    """A filesystem patch the agent applied; lists the changed files."""

    files: list[str]

    kind: t.Literal["patch"] = "patch"

    id: str | None = None
    """opencode part id (`prt_...`); see `Text::id`."""
