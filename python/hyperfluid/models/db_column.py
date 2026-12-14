# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DbColumn(BaseModel):
    """A column of the database as the migrations leave it."""

    added_in: str
    """The migration file that added it."""

    name: str

    sql_type: str | None = None
    """Its declared type (`TEXT`, `INTEGER`…); absent when the migration declares none."""
