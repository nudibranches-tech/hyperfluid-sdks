# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tag_response import TagResponse


@dataclasses.dataclass(kw_only=True)
class TagsResponse(BaseModel):
    """Tags for a repository under a project the caller may pull from."""

    repository: str
    """Full repository path `<org-slug>/<project-name>/<image>`."""

    tags: list[TagResponse]
