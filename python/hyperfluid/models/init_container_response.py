# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InitContainerResponse(BaseModel):
    """One init container, as returned to the UI."""

    args: list[str]

    command: list[str]

    inherit_env: bool

    mount_persistence: bool

    name: str

    image_repository: str | None = None
    """`None` when this init container follows the app's own image."""

    image_tag: str | None = None
