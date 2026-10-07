# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DeletePreviewDownstream(BaseModel):
    """A downstream resource that will be affected by the delete.
    Currently scoped to child tables for a schema preview; the shape is
    generic so we can add pipelines / queries later without breaking the
    contract."""

    kind: str
    """`trino_table` / `pipeline` — a short tag the UI switches on."""

    name: str

    detail: str | None = None
    """Optional hint surfaced next to the name (e.g. owner of the child
    table, next run time for a pipeline)."""
