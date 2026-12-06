# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_check_item import AccessCheckItem, AccessCheckItemParam


@dataclasses.dataclass(kw_only=True)
class ExplainAccessBody(BaseModel):
    """The `ExplainAccessBody` object."""

    checks: t.Sequence[AccessCheckItem | AccessCheckItemParam]
    """1 to 50 checks. Each one counts against 100 checks a minute."""


class ExplainAccessBodyParam(t.TypedDict):
    """The JSON of :class:`ExplainAccessBody` as a dict, keyed by its JSON names: methods take either."""

    checks: t.Sequence[AccessCheckItem | AccessCheckItemParam]
    """1 to 50 checks. Each one counts against 100 checks a minute."""
