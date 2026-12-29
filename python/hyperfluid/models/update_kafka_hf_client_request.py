# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kafka_client_quotas_dto import KafkaClientQuotasDto, KafkaClientQuotasDtoParam
    from .kafka_registry_access_dto import (
        KafkaRegistryAccessDto,
        KafkaRegistryAccessDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class UpdateKafkaHfClientRequest(BaseModel):
    """A field absent keeps its value; `null` clears it."""

    description: str | None | Unset = UNSET

    quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None | Unset = UNSET

    registry_access: (
        KafkaRegistryAccessDto | KafkaRegistryAccessDtoLiteral | None | Unset
    ) = UNSET


class UpdateKafkaHfClientRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateKafkaHfClientRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None

    registry_access: KafkaRegistryAccessDto | KafkaRegistryAccessDtoLiteral | None
