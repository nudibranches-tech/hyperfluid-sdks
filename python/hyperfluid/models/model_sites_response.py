# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .model_site_view import ModelSiteView


@dataclasses.dataclass(kw_only=True)
class ModelSitesResponse(BaseModel):
    """The organization's own certifications are not an input: the response only
    ever reports what the platform asserted on a site."""

    model: str

    sites: list[ModelSiteView]
