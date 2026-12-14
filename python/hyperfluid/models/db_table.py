# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .db_column import DbColumn


@dataclasses.dataclass(kw_only=True)
class DbTable(BaseModel):
    """A table of the database as the migrations leave it."""

    columns: list[DbColumn]

    created_in: str
    """The migration file that created it."""

    name: str
