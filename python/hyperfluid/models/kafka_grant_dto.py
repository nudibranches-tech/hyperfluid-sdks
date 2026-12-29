# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_operation_dto import KafkaOperationDto, KafkaOperationDtoLiteral
    from .kafka_pattern_type_dto import KafkaPatternTypeDto, KafkaPatternTypeDtoLiteral
    from .kafka_resource_type_dto import (
        KafkaResourceTypeDto,
        KafkaResourceTypeDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class KafkaGrantDto(BaseModel):
    """The `KafkaGrantDto` object."""

    name: str
    """1 to 249 characters. A topic name uses the characters Kafka accepts for one."""

    operations: list[KafkaOperationDto]
    """At least one operation. `write` does not imply `read`; `describe` is implied by any
    other operation on the resource."""

    pattern_type: KafkaPatternTypeDto

    resource_type: KafkaResourceTypeDto


class KafkaGrantDtoParam(t.TypedDict):
    """The JSON of :class:`KafkaGrantDto` as a dict, keyed by its JSON names: methods take either."""

    name: str
    """1 to 249 characters. A topic name uses the characters Kafka accepts for one."""

    operations: t.Sequence[KafkaOperationDto | KafkaOperationDtoLiteral]
    """At least one operation. `write` does not imply `read`; `describe` is implied by any
    other operation on the resource."""

    pattern_type: KafkaPatternTypeDto | KafkaPatternTypeDtoLiteral

    resource_type: KafkaResourceTypeDto | KafkaResourceTypeDtoLiteral
