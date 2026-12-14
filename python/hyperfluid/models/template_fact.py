# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TemplateFact(BaseModel):
    """The template `yggdrasil.yaml` names, and the newer one offered."""

    id: str

    name: str

    sign_in: bool
    """The template signs people in: a state seen as a Role can be rendered."""

    version: str

    available: str | None = None
