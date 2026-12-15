# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .part_kind import PartKind
    from .template_bucket import TemplateBucket
    from .template_database import TemplateDatabase
    from .template_volume import TemplateVolume


@dataclasses.dataclass(kw_only=True)
class TemplatePart(BaseModel):
    """One deployable part of a template, with what runs it and what it keeps."""

    health: str
    """The path the platform probes."""

    kind: PartKind

    name: str

    port: int

    runtime: str
    """"Python 3.12"."""

    bucket: TemplateBucket | None = None

    database: TemplateDatabase | None = None

    volume: TemplateVolume | None = None
