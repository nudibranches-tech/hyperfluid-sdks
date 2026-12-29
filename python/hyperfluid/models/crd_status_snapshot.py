# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CrdStatusSnapshot(BaseModel):
    """Live state of a table or a schema declared on the platform."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "extra_columns": "extraColumns",
        "missing_columns": "missingColumns",
    }

    phase: str
    """`Pending` / `Ready` / `Drifted` / `Failed` / `Terminating`.
    Stringly-typed because `TrinoSchema` and `TrinoTable` don't share
    the same phase enum (Drifted is Table-only)."""

    extra_columns: list[str] | None = None
    """Columns present in Trino but not declared in the spec. They are never dropped automatically.
    Empty for schemas."""

    message: str | None = None

    missing_columns: list[str] | None = None
    """Columns declared in the spec but absent from the Trino table. Empty for schemas."""
