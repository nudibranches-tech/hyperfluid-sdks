# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentDataSourceDto(BaseModel):
    """A data dock the agent may read."""

    data_dock_id: UUID
    """A data dock of the agent's own environment."""

    slug: str
    """The data dock's slug. Read from the data dock: the value sent in a request
    is ignored."""

    tables: list[str] | None = None
    """Fully-qualified tables (`catalog.schema.table`) the agent may read in
    this dock. Omitted or empty means the whole dock, which is what every
    agent created before this field gets."""


class _AiAgentDataSourceDtoParamRequired(t.TypedDict):
    data_dock_id: UUID
    """A data dock of the agent's own environment."""

    slug: str
    """The data dock's slug. Read from the data dock: the value sent in a request
    is ignored."""


class AiAgentDataSourceDtoParam(_AiAgentDataSourceDtoParamRequired, total=False):
    """The JSON of :class:`AiAgentDataSourceDto` as a dict, keyed by its JSON names: methods take either."""

    tables: list[str]
    """Fully-qualified tables (`catalog.schema.table`) the agent may read in
    this dock. Omitted or empty means the whole dock, which is what every
    agent created before this field gets."""
