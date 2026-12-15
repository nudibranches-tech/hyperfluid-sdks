# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .template_part import TemplatePart
    from .template_resource import TemplateResource


@dataclasses.dataclass(kw_only=True)
class Template(BaseModel):
    """The starting architecture of a new product (glossary: Template)."""

    id: str
    """`internal-web-app-python-v3`."""

    name: str
    """"Internal web app (Python) 3"."""

    parts: list[TemplatePart]

    sign_in: bool
    """The template signs people in: Access items can be enforced."""

    resources: list[TemplateResource] | None = None
    """The platform resources the template starts a product with, one per environment (template
    3: a PostgreSQL database and a bucket); empty for a template keeping SQLite on a volume."""
