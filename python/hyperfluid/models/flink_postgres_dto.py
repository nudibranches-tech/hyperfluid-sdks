# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkPostgresDto(BaseModel):
    """A database and user of a managed PostgreSQL instance of the same harbor."""

    database_name: str

    managed_postgresql_id: UUID

    user_id: UUID


class FlinkPostgresDtoParam(t.TypedDict):
    """The JSON of :class:`FlinkPostgresDto` as a dict, keyed by its JSON names: methods take either."""

    database_name: str

    managed_postgresql_id: UUID

    user_id: UUID
