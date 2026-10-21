# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_verb_decision import DataVerbDecision


@dataclasses.dataclass(kw_only=True)
class EffectiveDataAccessResponse(BaseModel):
    """The `EffectiveDataAccessResponse` object."""

    catalog: str

    data_dock_id: UUID

    schema: str

    table: str

    verbs: list[DataVerbDecision]
    """One decision per verb, in the order describe, select, insert, update,
    delete, annotate, alter, create, drop."""
