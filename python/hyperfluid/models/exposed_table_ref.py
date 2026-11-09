# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExposedTableRef(BaseModel):
    """A `(schema, table)` pair in a catalog's exposure allowlist."""

    schema_name: str

    table_name: str


class ExposedTableRefParam(t.TypedDict):
    """The JSON of :class:`ExposedTableRef` as a dict, keyed by its JSON names: methods take either."""

    schema_name: str

    table_name: str
