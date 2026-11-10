# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ActionParameter(BaseModel):
    """One declared parameter of an [`ActionType`] — a named input mapped to a
    backing column *through* a property of the target object type
    (`property_api_name`), never a raw column. At execution the property
    resolves to its `source_column` + `data_type`, and the caller-supplied
    value is rendered to a typed SQL literal — the only way a value enters DML."""

    api_name: str
    """Machine name the caller uses as the key in `ExecuteActionRequest.parameters`."""

    data_type: str
    """Semantic type driving literal rendering (string/integer/double/...),
    re-derived from the resolved property at execution time; carried here so
    the definition is self-describing."""

    display_name: str

    property_api_name: str
    """The target object type's property this parameter writes — resolved to a
    physical `source_column` at execution time."""

    required: bool | None = None


class _ActionParameterParamRequired(t.TypedDict):
    api_name: str
    """Machine name the caller uses as the key in `ExecuteActionRequest.parameters`."""

    data_type: str
    """Semantic type driving literal rendering (string/integer/double/...),
    re-derived from the resolved property at execution time; carried here so
    the definition is self-describing."""

    display_name: str

    property_api_name: str
    """The target object type's property this parameter writes — resolved to a
    physical `source_column` at execution time."""


class ActionParameterParam(_ActionParameterParamRequired, total=False):
    """The JSON of :class:`ActionParameter` as a dict, keyed by its JSON names: methods take either."""

    required: bool
