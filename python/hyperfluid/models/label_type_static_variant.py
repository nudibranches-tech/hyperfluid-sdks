# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LabelTypeStaticVariant(BaseModel):
    """Static label - fixed category path"""

    type: t.Literal["static"] = "static"


class LabelTypeStaticVariantParam(t.TypedDict):
    """The JSON of :class:`LabelTypeStaticVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["static"]
