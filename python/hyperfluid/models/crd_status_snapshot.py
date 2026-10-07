# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CrdStatusSnapshot(BaseModel):
    """Projection of a Hyperfluid CRD's `.status` subresource, suitable for
    surfacing in list endpoints so the UI can render a live status badge
    without having to call kube-apiserver itself.

    - For `TrinoSchema`: `phase` + `message` are populated; drift fields
      stay empty.
    - For `TrinoTable`: all four fields are meaningful — `missing_columns`
      and `extra_columns` come from the reconciler's drift detection."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "extra_columns": "extraColumns",
        "missing_columns": "missingColumns",
    }

    phase: str
    """`Pending` / `Ready` / `Drifted` / `Failed` / `Terminating`.
    Stringly-typed because `TrinoSchema` and `TrinoTable` don't share
    the same phase enum (Drifted is Table-only)."""

    extra_columns: list[str] | None = None
    """Columns present in Trino but not declared in the CRD spec. The
    reconciler never drops these automatically. Empty for schemas."""

    message: str | None = None

    missing_columns: list[str] | None = None
    """Columns declared in the CRD spec but absent from the actual Trino
    table (subject to opt-in migration). Empty for schemas."""
