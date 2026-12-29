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
class CreateKafkaHfClientRequest(BaseModel):
    """The `CreateKafkaHfClientRequest` object."""

    name: str
    """A DNS label of at most 40 characters that does not start with `hf-`."""

    description: str | None | Unset = UNSET

    quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None | Unset = UNSET

    registry_access: (
        KafkaRegistryAccessDto | KafkaRegistryAccessDtoLiteral | None | Unset
    ) = UNSET


class _CreateKafkaHfClientRequestParamRequired(t.TypedDict):
    name: str
    """A DNS label of at most 40 characters that does not start with `hf-`."""


class CreateKafkaHfClientRequestParam(
    _CreateKafkaHfClientRequestParamRequired, total=False
):
    """The JSON of :class:`CreateKafkaHfClientRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None

    registry_access: KafkaRegistryAccessDto | KafkaRegistryAccessDtoLiteral | None
