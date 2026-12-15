# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .field_kind import FieldKind, FieldKindLiteral


@dataclasses.dataclass(kw_only=True)
class Field(BaseModel):
    """The `Field` object."""

    id: str

    kind: FieldKind

    label: str

    required: bool

    refers_to: str | None = None
    """The entity a `ref` points to."""

    values: list[str] | None = None
    """The allowed values of an `enum`; empty for every other kind."""


class _FieldParamRequired(t.TypedDict):
    id: str

    kind: FieldKind | FieldKindLiteral

    label: str

    required: bool


class FieldParam(_FieldParamRequired, total=False):
    """The JSON of :class:`Field` as a dict, keyed by its JSON names: methods take either."""

    refers_to: str | None
    """The entity a `ref` points to."""

    values: list[str]
    """The allowed values of an `enum`; empty for every other kind."""
