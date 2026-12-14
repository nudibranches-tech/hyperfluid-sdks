# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .database_engine import DatabaseEngine
    from .db_table import DbTable
    from .fact_origin import FactOrigin


@dataclasses.dataclass(kw_only=True)
class ArchDatabase(BaseModel):
    """Where a part keeps its data, with the tables its migrations create."""

    declared_in: FactOrigin

    engine: DatabaseEngine

    engine_from: FactOrigin

    id: str

    name: str
    """`app.db`, or the resource's name."""

    part: str

    tables: list[DbTable]

    migrations_dir: str | None = None
    """The directory of its migrations, from the repository root."""

    path: str | None = None
    """The file of a SQLite database."""

    volume: str | None = None
    """The volume it lives on."""
