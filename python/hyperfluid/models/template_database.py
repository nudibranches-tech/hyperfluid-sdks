# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TemplateDatabase(BaseModel):
    """The `TemplateDatabase` object."""

    engine: str
    """"SQLite"."""

    name: str
    """"app.db"."""
