# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .org_feature import OrgFeature


@dataclasses.dataclass(kw_only=True)
class OrgFeatureState(BaseModel):
    """The `OrgFeatureState` object."""

    available: bool
    """Whether this deployment ships the product at all: its own Helm switch
    and every switch of what it requires, transitively, are on. A product
    that is not `available` cannot be requested (`FEATURE_UNAVAILABLE`);
    one that is `available` but not `enabled` can (ADR-0077)."""

    enabled: bool

    feature: OrgFeature

    requestable: bool
    """Whether the organization may ask for the product through an access
    request (ADR-0077): false for a product only a platform admin turns on
    from the cockpit, or one that needs such a product the org lacks. The
    console shows no request form and no locked entry for it."""
