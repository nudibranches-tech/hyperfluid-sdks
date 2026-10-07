# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectInstance(BaseModel):
    """One resolved row of an object type's backing table, keyed by property
    `api_name` (not physical column) so the shape matches the semantic model."""

    primary_key: t.Any
    """Value of the primary-key column for this row — the handle used to fetch
    this instance or traverse a link from it."""

    properties: t.Any
    """`property api_name -> value` for every source-column-mapped property."""

    title: str | None = None
    """The `is_title` property's value when the object type designates one — a
    human label for the instance (e.g. a patient's name)."""
