# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Term(BaseModel):
    """A word of the product (`v<n>`, shown V-n): what it means and how each language says it."""

    id: str

    term: str

    entity: str | None = None

    means: str | None = None

    never: list[str] | None = None
    """Words never to use for it."""

    say: dict[str, str] | None = None
    """The word per language code (`en: Batch`, `fr: Lot`)."""


class _TermParamRequired(t.TypedDict):
    id: str

    term: str


class TermParam(_TermParamRequired, total=False):
    """The JSON of :class:`Term` as a dict, keyed by its JSON names: methods take either."""

    entity: str | None

    means: str

    never: list[str]
    """Words never to use for it."""

    say: dict[str, str]
    """The word per language code (`en: Batch`, `fr: Lot`)."""
