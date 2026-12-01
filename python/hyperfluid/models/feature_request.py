# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .org_feature import OrgFeature, OrgFeatureLiteral


@dataclasses.dataclass(kw_only=True)
class FeatureRequest(BaseModel):
    """A product (an [`OrgFeature`]) the organization does not have yet."""

    feature: OrgFeature


class FeatureRequestParam(t.TypedDict):
    """The JSON of :class:`FeatureRequest` as a dict, keyed by its JSON names: methods take either."""

    feature: OrgFeature | OrgFeatureLiteral
