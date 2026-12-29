# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_protocol_dto import EgressProtocolDto, EgressProtocolDtoLiteral


@dataclasses.dataclass(kw_only=True)
class EgressPortDto(BaseModel):
    """The `EgressPortDto` object."""

    port: int

    protocol: EgressProtocolDto

    end_port: int | None = None


class _EgressPortDtoParamRequired(t.TypedDict):
    port: int

    protocol: EgressProtocolDto | EgressProtocolDtoLiteral


class EgressPortDtoParam(_EgressPortDtoParamRequired, total=False):
    """The JSON of :class:`EgressPortDto` as a dict, keyed by its JSON names: methods take either."""

    end_port: int | None
