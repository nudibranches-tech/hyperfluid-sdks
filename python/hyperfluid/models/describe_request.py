# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .describe_area import DescribeArea, DescribeAreaLiteral


@dataclasses.dataclass(kw_only=True)
class DescribeRequest(BaseModel):
    """`POST …/products/{id}/describe`: which drift chip asked (it only filters the page)."""

    area: DescribeArea | DescribeAreaLiteral | None | Unset = UNSET


class DescribeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`DescribeRequest` as a dict, keyed by its JSON names: methods take either."""

    area: DescribeArea | DescribeAreaLiteral | None
