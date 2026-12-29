# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .stream_connector_action_dto import (
        StreamConnectorActionDto,
        StreamConnectorActionDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class StreamConnectorActionRequest(BaseModel):
    """The `StreamConnectorActionRequest` object."""

    action: StreamConnectorActionDto | StreamConnectorActionDtoLiteral


class StreamConnectorActionRequestParam(t.TypedDict):
    """The JSON of :class:`StreamConnectorActionRequest` as a dict, keyed by its JSON names: methods take either."""

    action: StreamConnectorActionDto | StreamConnectorActionDtoLiteral
