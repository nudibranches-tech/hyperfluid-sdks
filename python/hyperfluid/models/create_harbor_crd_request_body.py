# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateHarborCrdRequestBody(BaseModel):
    """The `CreateHarborCrdRequestBody` object."""

    name: str

    slug: str


class CreateHarborCrdRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CreateHarborCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    name: str

    slug: str
