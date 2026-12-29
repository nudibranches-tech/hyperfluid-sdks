# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .connector_direction_dto import ConnectorDirectionDto


@dataclasses.dataclass(kw_only=True)
class StreamConnectorKindResponse(BaseModel):
    """One kind of the closed connector catalog."""

    config_schema: dict[str, t.Any]
    """The JSON Schema of the config member of this kind (`x-config-key` names the member of
    the request's `config` object that holds it)."""

    default_tasks_max: int
    """The `tasks_max` a connector of this kind gets when the request leaves it out."""

    direction: ConnectorDirectionDto

    display_name: str

    external_endpoint: bool
    """The connector dials a host outside the platform: it needs the organization's
    `stream_connect_external_endpoints` rule."""

    kind: str
    """`postgres-cdc`, `iceberg-sink`, `http-sink`, `s3-sink`, `s3-source`, `jdbc-sink`,
    `mqtt-source` or `mqtt-sink`."""

    license: str

    max_tasks_max: int
    """The most `tasks_max` a connector of this kind accepts."""

    plugin_version: str
