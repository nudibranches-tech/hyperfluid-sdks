# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ProposedProperty(BaseModel):
    """One proposed [`PropertyDefinition`] on a [`ProposedObjectType`]."""

    api_name: str

    data_type: str
    """One of string|integer|double|boolean|date|timestamp (open-ended like
    [`PropertyDefinition::data_type`] — not validated against a closed
    set, since the vocabulary is free-form by design)."""

    display_name: str

    source_column: str

    description: str | None = None

    is_primary_key: bool | None = None

    is_title: bool | None = None


class _ProposedPropertyParamRequired(t.TypedDict):
    api_name: str

    data_type: str
    """One of string|integer|double|boolean|date|timestamp (open-ended like
    [`PropertyDefinition::data_type`] — not validated against a closed
    set, since the vocabulary is free-form by design)."""

    display_name: str

    source_column: str


class ProposedPropertyParam(_ProposedPropertyParamRequired, total=False):
    """The JSON of :class:`ProposedProperty` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    is_primary_key: bool

    is_title: bool
