# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tags_rewrite_log import TagsRewriteLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventTagsRewriteVariant(BaseModel):
    """A member renamed, merged or deleted a tag across the organization's
    resources. One event per rewrite,
    written after the commit; it carries counts per kind, never resource
    ids. The actor is the request's `oauth_id`."""

    data: TagsRewriteLog

    type: t.Literal["tags_rewrite"] = "tags_rewrite"
