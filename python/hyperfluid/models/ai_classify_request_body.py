# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AiClassifyRequestBody(BaseModel):
    """Request for AI classification."""

    data_dock_id: UUID

    table_fqdns: list[str]
    """List of fully qualified table names to classify"""

    model_name: str | None | Unset = UNSET
    """Optional model name (defaults to org's configured model)"""


class _AiClassifyRequestBodyParamRequired(t.TypedDict):
    data_dock_id: UUID

    table_fqdns: list[str]
    """List of fully qualified table names to classify"""


class AiClassifyRequestBodyParam(_AiClassifyRequestBodyParamRequired, total=False):
    """The JSON of :class:`AiClassifyRequestBody` as a dict, keyed by its JSON names: methods take either."""

    model_name: str | None
    """Optional model name (defaults to org's configured model)"""
