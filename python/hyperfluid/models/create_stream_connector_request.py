# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .stream_connector_state_dto import (
        StreamConnectorStateDto,
        StreamConnectorStateDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class CreateStreamConnectorRequest(BaseModel):
    """A create. Not `Debug`: it carries the credentials."""

    config: dict[str, t.Any]
    """The config of the kind: `{"<member>": {...}}`, exactly the member the kind names."""

    kafka_service_id: UUID

    kind: str
    """A kind of the catalog (`GET .../stream-connectors/catalog`). Immutable."""

    name: str
    """A DNS label, unique in the environment."""

    credentials: dict[str, str] | None | Unset = UNSET
    """Secret values (`token`, `username`, `password` as the kind allows). Never
    returned."""

    state: StreamConnectorStateDto | StreamConnectorStateDtoLiteral | None | Unset = (
        UNSET
    )

    tasks_max: int | None | Unset = UNSET
    """At most the catalog maximum of the kind. Absent: the catalog default."""


class _CreateStreamConnectorRequestParamRequired(t.TypedDict):
    config: dict[str, t.Any]
    """The config of the kind: `{"<member>": {...}}`, exactly the member the kind names."""

    kafka_service_id: UUID

    kind: str
    """A kind of the catalog (`GET .../stream-connectors/catalog`). Immutable."""

    name: str
    """A DNS label, unique in the environment."""


class CreateStreamConnectorRequestParam(
    _CreateStreamConnectorRequestParamRequired, total=False
):
    """The JSON of :class:`CreateStreamConnectorRequest` as a dict, keyed by its JSON names: methods take either."""

    credentials: dict[str, str] | None
    """Secret values (`token`, `username`, `password` as the kind allows). Never
    returned."""

    state: StreamConnectorStateDto | StreamConnectorStateDtoLiteral | None

    tasks_max: int | None
    """At most the catalog maximum of the kind. Absent: the catalog default."""
