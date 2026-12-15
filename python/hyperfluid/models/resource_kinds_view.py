# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .offered_model_view import OfferedModelView
    from .resource_kind_view import ResourceKindView


@dataclasses.dataclass(kw_only=True)
class ResourceKindsView(BaseModel):
    """What a product's Spec may declare as resources, as the organization offers it now."""

    kinds: list[ResourceKindView]

    models: list[OfferedModelView]
    """The models a `model` resource may name."""

    name_prefix: str
    """What every resource name of the product starts with (`ygg-<product>-`)."""
