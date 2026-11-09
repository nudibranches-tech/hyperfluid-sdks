# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .proposed_property import ProposedProperty, ProposedPropertyParam


@dataclasses.dataclass(kw_only=True)
class ProposedObjectType(BaseModel):
    """One proposed [`ObjectType`], ungrounded (no `id`/`organization_id` — those
    only exist once `apply_proposal` persists it)."""

    api_name: str

    backing_table: str

    display_name: str

    primary_key_column: str

    properties: list[ProposedProperty]

    description: str | None = None

    plural_display_name: str | None = None


class _ProposedObjectTypeParamRequired(t.TypedDict):
    api_name: str

    backing_table: str

    display_name: str

    primary_key_column: str

    properties: t.Sequence[ProposedProperty | ProposedPropertyParam]


class ProposedObjectTypeParam(_ProposedObjectTypeParamRequired, total=False):
    """The JSON of :class:`ProposedObjectType` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    plural_display_name: str | None
