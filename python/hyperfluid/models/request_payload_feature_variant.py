# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .feature_request import FeatureRequest, FeatureRequestParam


@dataclasses.dataclass(kw_only=True)
class RequestPayloadFeatureVariant(BaseModel):
    """The `RequestPayloadFeatureVariant` object."""

    kind: t.Literal["feature"] = "feature"

    payload: FeatureRequest


class RequestPayloadFeatureVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadFeatureVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["feature"]

    payload: FeatureRequest | FeatureRequestParam
