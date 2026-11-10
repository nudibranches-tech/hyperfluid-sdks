# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_table_fields import FakerTableFields, FakerTableFieldsParam


@dataclasses.dataclass(kw_only=True)
class CreateFakerTableStructuredRequest(BaseModel):
    """The `CreateFakerTableStructuredRequest` object."""

    fields: t.Sequence[FakerTableFields | FakerTableFieldsParam]

    table_name: str


class CreateFakerTableStructuredRequestParam(t.TypedDict):
    """The JSON of :class:`CreateFakerTableStructuredRequest` as a dict, keyed by its JSON names: methods take either."""

    fields: t.Sequence[FakerTableFields | FakerTableFieldsParam]

    table_name: str
