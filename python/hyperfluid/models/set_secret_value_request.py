# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetSecretValueRequest(BaseModel):
    """`PUT …/environments/{environment}/secrets/{resource_id}`: the value of a `secret` resource. It
    is written to the Secret Manager and never returned by any route nor logged."""

    value: str


class SetSecretValueRequestParam(t.TypedDict):
    """The JSON of :class:`SetSecretValueRequest` as a dict, keyed by its JSON names: methods take either."""

    value: str
