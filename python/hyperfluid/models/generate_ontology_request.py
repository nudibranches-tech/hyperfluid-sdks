# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class GenerateOntologyRequest(BaseModel):
    """Body for `POST /ontology/generate` — points the copilot at a Data Dock
    (and optionally narrows the grounding to one catalog/schema/table set)."""

    data_dock_id: UUID
    """Data Dock whose schema grounds the generation (fetched with the
    caller's own JWT — same trust boundary as the dashboard copilot and
    the SQL editor)."""

    catalog: str | None | Unset = UNSET
    """Narrow grounding to one catalog (defaults to every catalog visible
    through the dock)."""

    instructions: str | None | Unset = UNSET
    """Free-form extra guidance appended to the system prompt ("skip the
    audit_* tables", "prefer plural display names in French"...)."""

    model: str | None | Unset = UNSET
    """Model override; defaults to the platform's generation model."""

    schema: str | None | Unset = UNSET
    """Narrow grounding to one schema within `catalog`."""

    tables: list[str] | None = None
    """Narrow grounding to specific tables (by name, any schema/catalog
    matched above). Empty means "every table in scope"."""
