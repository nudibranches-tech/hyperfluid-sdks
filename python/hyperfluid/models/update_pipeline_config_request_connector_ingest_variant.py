# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestConnectorIngestVariant(BaseModel):
    """An open data import run by a connector."""

    connector_slug: str

    data_container_id: UUID

    params: dict[str, t.Any]

    schema_name: str

    table_name: str

    type: t.Literal["connector_ingest"] = "connector_ingest"

    schedule: str | None = None


class _UpdatePipelineConfigRequestConnectorIngestVariantParamRequired(t.TypedDict):
    connector_slug: str

    data_container_id: UUID

    params: dict[str, t.Any]

    schema_name: str

    table_name: str

    type: t.Literal["connector_ingest"]


class UpdatePipelineConfigRequestConnectorIngestVariantParam(
    _UpdatePipelineConfigRequestConnectorIngestVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestConnectorIngestVariant` as a dict, keyed by its JSON names: methods take either."""

    schedule: str | None
