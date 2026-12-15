# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetBuilderEgressRequest(BaseModel):
    """Replace the hosts allowed for the product's Builder sessions (to take some away)."""

    fqdns: list[str]


class SetBuilderEgressRequestParam(t.TypedDict):
    """The JSON of :class:`SetBuilderEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    fqdns: list[str]
