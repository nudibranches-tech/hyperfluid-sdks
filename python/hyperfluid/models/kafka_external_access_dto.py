# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_external_access_mode_dto import (
        KafkaExternalAccessModeDto,
        KafkaExternalAccessModeDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class KafkaExternalAccessDto(BaseModel):
    """The `KafkaExternalAccessDto` object."""

    mode: KafkaExternalAccessModeDto | KafkaExternalAccessModeDtoLiteral


class KafkaExternalAccessDtoParam(t.TypedDict):
    """The JSON of :class:`KafkaExternalAccessDto` as a dict, keyed by its JSON names: methods take either."""

    mode: KafkaExternalAccessModeDto | KafkaExternalAccessModeDtoLiteral
