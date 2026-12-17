# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_edit_limit import PipelineEditLimit
    from .pipeline_edit_scope import PipelineEditScope
    from .pipeline_type import PipelineType
    from .update_pipeline_config_request import UpdatePipelineConfigRequest


@dataclasses.dataclass(kw_only=True)
class PipelineEditableConfig(BaseModel):
    """The settings of an existing pipeline, rebuilt from its stored definition
    for an edit form. Credentials come back as secret references only: a key
    stored inline is never returned, its field is listed in
    `literal_credentials` instead and an edit that leaves it blank keeps it."""

    config: UpdatePipelineConfigRequest

    literal_credentials: list[str]
    """Dotted paths of the credentials stored inline, e.g.
    `classification.api_key`."""

    name: str

    pipeline_id: UUID

    pipeline_type: PipelineType

    schedule: str
    """Current cron expression or `"one_off"`."""

    scope: PipelineEditScope

    limit: PipelineEditLimit | None = None

    max_duration_minutes: int | None = None
