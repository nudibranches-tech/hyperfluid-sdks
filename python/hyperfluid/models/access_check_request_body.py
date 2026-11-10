# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_check_item import AccessCheckItem, AccessCheckItemParam


@dataclasses.dataclass(kw_only=True)
class AccessCheckRequestBody(BaseModel):
    """The `AccessCheckRequestBody` object."""

    checks: t.Sequence[AccessCheckItem | AccessCheckItemParam]


class AccessCheckRequestBodyParam(t.TypedDict):
    """The JSON of :class:`AccessCheckRequestBody` as a dict, keyed by its JSON names: methods take either."""

    checks: t.Sequence[AccessCheckItem | AccessCheckItemParam]
