# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kafka_grant_dto import KafkaGrantDto, KafkaGrantDtoParam


@dataclasses.dataclass(kw_only=True)
class UpdateKafkaHfAccessRequest(BaseModel):
    """A field absent keeps its value."""

    full_access: bool | None | Unset = UNSET

    grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None | Unset = UNSET


class UpdateKafkaHfAccessRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateKafkaHfAccessRequest` as a dict, keyed by its JSON names: methods take either."""

    full_access: bool | None

    grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None
