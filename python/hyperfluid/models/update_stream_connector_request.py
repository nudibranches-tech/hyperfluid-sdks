# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .stream_connector_state_dto import (
        StreamConnectorStateDto,
        StreamConnectorStateDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class UpdateStreamConnectorRequest(BaseModel):
    """An edit. Not `Debug`: it carries the credentials. The kind is immutable."""

    config: dict[str, t.Any] | None | Unset = UNSET
    """The whole new config of the connector's kind."""

    credentials: dict[str, str] | None | Unset = UNSET
    """Replaces the whole credential set; an empty object removes it."""

    state: StreamConnectorStateDto | StreamConnectorStateDtoLiteral | None | Unset = (
        UNSET
    )

    tasks_max: int | None | Unset = UNSET
    """`null` clears the override: the catalog default applies."""


class UpdateStreamConnectorRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateStreamConnectorRequest` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, t.Any] | None
    """The whole new config of the connector's kind."""

    credentials: dict[str, str] | None
    """Replaces the whole credential set; an empty object removes it."""

    state: StreamConnectorStateDto | StreamConnectorStateDtoLiteral | None

    tasks_max: int | None
    """`null` clears the override: the catalog default applies."""
