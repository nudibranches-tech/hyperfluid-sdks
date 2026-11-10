# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergColumnDefinition(BaseModel):
    """Column definition for table creation"""

    data_type: str

    name: str

    nullable: bool

    comment: str | None = None


class _IcebergColumnDefinitionParamRequired(t.TypedDict):
    data_type: str

    name: str

    nullable: bool


class IcebergColumnDefinitionParam(_IcebergColumnDefinitionParamRequired, total=False):
    """The JSON of :class:`IcebergColumnDefinition` as a dict, keyed by its JSON names: methods take either."""

    comment: str | None
