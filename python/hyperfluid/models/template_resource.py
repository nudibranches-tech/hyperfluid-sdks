# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .template_resource_kind import TemplateResourceKind


@dataclasses.dataclass(kw_only=True)
class TemplateResource(BaseModel):
    """A platform resource a template provisions."""

    kind: TemplateResourceKind

    name: str
    """The resource's id in the Spec (`db`, `files`); each environment's resource is named after
    it and the product (`ygg-<slug>-db`)."""
