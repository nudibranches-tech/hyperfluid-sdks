# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .field_kind import FieldKind, FieldKindLiteral


@dataclasses.dataclass(kw_only=True)
class FileColumn(BaseModel):
    """A column of the file: its header as written, the id a field would take, and the kind of value
    it holds."""

    id: str
    """snake_case, unique in the file: what a field of the app would be named."""

    kind: FieldKind

    label: str
    """The header as it reads in the file."""


class FileColumnParam(t.TypedDict):
    """The JSON of :class:`FileColumn` as a dict, keyed by its JSON names: methods take either."""

    id: str
    """snake_case, unique in the file: what a field of the app would be named."""

    kind: FieldKind | FieldKindLiteral

    label: str
    """The header as it reads in the file."""
