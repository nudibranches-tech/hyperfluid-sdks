# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MigrationFile(BaseModel):
    """A migration file of the product's repository (`migrations/<YYYYMMDDHHMMSS>_<what>.sql`), as the
    app applies it: by name order."""

    name: str
    """The file name, what the app records in `schema_migrations`."""

    path: str
    """From the repository root."""

    sql: str

    tables: list[str]
    """The tables it creates, alters or drops, each once, in order."""
