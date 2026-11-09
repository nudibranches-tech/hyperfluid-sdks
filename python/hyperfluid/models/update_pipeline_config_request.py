# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .update_pipeline_config_request_g_drive_variant import (
    UpdatePipelineConfigRequestGDriveVariant,
    UpdatePipelineConfigRequestGDriveVariantParam,
)
from .update_pipeline_config_request_share_point_variant import (
    UpdatePipelineConfigRequestSharePointVariant,
    UpdatePipelineConfigRequestSharePointVariantParam,
)

UpdatePipelineConfigRequest: t.TypeAlias = t.Annotated[
    UpdatePipelineConfigRequestSharePointVariant
    | UpdatePipelineConfigRequestGDriveVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "share_point": UpdatePipelineConfigRequestSharePointVariant,
            "g_drive": UpdatePipelineConfigRequestGDriveVariant,
        },
    ),
]
"""Discriminated union for pipeline *config update* requests.

Deliberately not every [`CreatePipelineRequestV2`] variant: it only grows a
case once an editor for that pipeline type exists, so the exhaustive
`match` this type's methods use can never silently no-op a variant nobody
wired up yet. SharePoint and GDrive are the same pipeline shape with a
different source (see the doc comment on `create_sharepoint_pipeline_crd`),
so they arrived together; other pipeline types stay editable only through
[`UpdatePipelineRequest`]'s `suspend`/`max_duration_minutes` until they get
their own editor.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

UpdatePipelineConfigRequestParam: t.TypeAlias = (
    UpdatePipelineConfigRequestSharePointVariantParam
    | UpdatePipelineConfigRequestGDriveVariantParam
)
"""The JSON of a :data:`UpdatePipelineConfigRequest` variant as a dict, its `type` naming it: methods take either."""
